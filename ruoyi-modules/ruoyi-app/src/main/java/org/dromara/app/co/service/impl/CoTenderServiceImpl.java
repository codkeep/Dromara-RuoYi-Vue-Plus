package org.dromara.app.co.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.app.co.domain.CoTender;
import org.dromara.app.co.domain.CoTenderSupplier;
import org.dromara.app.co.domain.bo.CoTenderBo;
import org.dromara.app.co.domain.bo.CoTenderSupplierBo;
import org.dromara.app.co.domain.vo.CoTenderSupplierVo;
import org.dromara.app.co.domain.vo.CoTenderVo;
import org.dromara.app.co.mapper.CoTenderMapper;
import org.dromara.app.co.mapper.CoTenderSupplierMapper;
import org.dromara.app.co.service.ICoTenderService;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.springframework.stereotype.Service;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * 招标主Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class CoTenderServiceImpl implements ICoTenderService {

    private static final String TENDER_BUSINESS_TYPE = "co_tender";

    private final CoTenderMapper baseMapper;
    private final CoTenderSupplierMapper tenderSupplierMapper;
    private final JdbcTemplate jdbcTemplate;

    @Override
    public CoTenderVo queryById(Long id) {
        CoTenderVo vo = baseMapper.selectVoById(id);
        if (vo != null) {
            enrichTenderVos(List.of(vo));
        }
        return vo;
    }

    @Override
    public TableDataInfo<CoTenderVo> queryPageList(CoTenderBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<CoTender> lqw = buildQueryWrapper(bo);
        Page<CoTenderVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        enrichTenderVos(result.getRecords());
        return TableDataInfo.build(result);
    }

    @Override
    public List<CoTenderVo> queryList(CoTenderBo bo) {
        LambdaQueryWrapper<CoTender> lqw = buildQueryWrapper(bo);
        List<CoTenderVo> list = baseMapper.selectVoList(lqw);
        enrichTenderVos(list);
        return list;
    }

    private LambdaQueryWrapper<CoTender> buildQueryWrapper(CoTenderBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<CoTender> lqw = Wrappers.lambdaQuery();
        lqw.orderByDesc(CoTender::getId);
        lqw.like(StringUtils.isNotBlank(bo.getProjectName()), CoTender::getProjectName, bo.getProjectName());
        lqw.eq(bo.getTenderMethodId() != null, CoTender::getTenderMethodId, bo.getTenderMethodId());
        lqw.eq(bo.getAttachmentCount() != null, CoTender::getAttachmentCount, bo.getAttachmentCount());
        lqw.eq(bo.getBidOpenTime() != null, CoTender::getBidOpenTime, bo.getBidOpenTime());
        lqw.eq(bo.getBidStartTime() != null, CoTender::getBidStartTime, bo.getBidStartTime());
        lqw.eq(bo.getBidEndTime() != null, CoTender::getBidEndTime, bo.getBidEndTime());
        lqw.eq(StringUtils.isNotBlank(bo.getTenderRequirement()), CoTender::getTenderRequirement,
                bo.getTenderRequirement());
        lqw.eq(bo.getWinningSupplierId() != null, CoTender::getWinningSupplierId, bo.getWinningSupplierId());
        lqw.eq(bo.getWinningPrice() != null, CoTender::getWinningPrice, bo.getWinningPrice());
        applyBidStatusFilter(lqw, bo.getBidStatus());
        applyBidTimeRangeFilter(lqw, params);
        return lqw;
    }

    private void applyBidTimeRangeFilter(LambdaQueryWrapper<CoTender> lqw, Map<String, Object> params) {
        if (params == null) {
            return;
        }
        Date beginBid = parseParamDate(params.get("beginBidTime"));
        Date endBid = parseParamDate(params.get("endBidTime"));
        if (beginBid != null && endBid != null) {
            lqw.apply(
                    "bid_start_time IS NOT NULL AND bid_end_time IS NOT NULL AND bid_start_time <= {0} AND bid_end_time >= {1}",
                    endBid, beginBid);
        } else if (beginBid != null) {
            lqw.and(w -> w.isNull(CoTender::getBidEndTime).or().ge(CoTender::getBidEndTime, beginBid));
        } else if (endBid != null) {
            lqw.and(w -> w.isNull(CoTender::getBidStartTime).or().le(CoTender::getBidStartTime, endBid));
        }
    }

    private static Date parseParamDate(Object value) {
        if (value instanceof Date d) {
            return d;
        }
        if (value instanceof String s && StringUtils.isNotBlank(s)) {
            try {
                return java.sql.Timestamp.valueOf(s.replace("T", " "));
            } catch (IllegalArgumentException ignored) {
                return null;
            }
        }
        return null;
    }

    private void applyBidStatusFilter(LambdaQueryWrapper<CoTender> lqw, String bidStatus) {
        if (StringUtils.isBlank(bidStatus)) {
            return;
        }
        String key = normalizeBidStatusKey(bidStatus);
        switch (key) {
            case "ended" -> lqw.isNotNull(CoTender::getWinningSupplierId);
            case "published" -> lqw.isNull(CoTender::getWinningSupplierId);
            default -> {
            }
        }
    }

    private static String normalizeBidStatusKey(String bidStatus) {
        String s = bidStatus.trim();
        return switch (s) {
            case "已结束" -> "ended";
            case "已发布" -> "published";
            default -> s;
        };
    }

    private void enrichTenderVos(List<CoTenderVo> vos) {
        if (vos == null || vos.isEmpty()) {
            return;
        }
        List<Long> tenderIds = vos.stream().map(CoTenderVo::getId).filter(Objects::nonNull).toList();
        if (tenderIds.isEmpty()) {
            return;
        }
        LambdaQueryWrapper<CoTenderSupplier> supQ = Wrappers.lambdaQuery();
        supQ.in(CoTenderSupplier::getTenderId, tenderIds);
        supQ.orderByAsc(CoTenderSupplier::getId);
        List<CoTenderSupplierVo> allSuppliers = tenderSupplierMapper.selectVoList(supQ);
        Map<Long, List<CoTenderSupplierVo>> byTender = new HashMap<>();
        for (CoTenderSupplierVo s : allSuppliers) {
            byTender.computeIfAbsent(s.getTenderId(), k -> new ArrayList<>()).add(s);
        }
        for (CoTenderVo vo : vos) {
            List<CoTenderSupplierVo> suppliers = byTender.getOrDefault(vo.getId(), List.of());
            Long winId = vo.getWinningSupplierId();
            String winName = null;
            for (CoTenderSupplierVo s : suppliers) {
                boolean win = winId != null && winId.equals(s.getId());
                s.setWinningSupplier(win);
                if (win) {
                    winName = s.getSupplierName();
                }
            }
            vo.setSupplierList(suppliers);
            vo.setSupplierCount(suppliers.size());
            vo.setWinningSupplierName(winName);
            vo.setBidStatus(computeBidStatus(vo.getWinningSupplierId(), vo.getBidStartTime(), vo.getBidEndTime()));
        }
    }

    private static String computeBidStatus(Long winningSupplierId, Date bidStartTime, Date bidEndTime) {
        if (winningSupplierId != null) {
            return "ended";
        }
        return "published";
    }

    @Override
    public Boolean insertByBo(CoTenderBo bo) {
        CoTender add = MapstructUtils.convert(bo, CoTender.class);
        add.setWinningSupplierId(null);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (!flag) {
            return false;
        }
        bo.setId(add.getId());
        Long winningId = syncSupplierRows(add.getId(), bo.getSupplierList());
        bindSupplierFiles(add.getId(), bo.getSupplierList());
        if (winningId != null) {
            baseMapper.update(null, new LambdaUpdateWrapper<CoTender>()
                    .eq(CoTender::getId, add.getId())
                    .set(CoTender::getWinningSupplierId, winningId));
        }
        return true;
    }

    @Override
    public Boolean updateByBo(CoTenderBo bo) {
        Long winningId = syncSupplierRows(bo.getId(), bo.getSupplierList());
        bindSupplierFiles(bo.getId(), bo.getSupplierList());
        CoTender update = MapstructUtils.convert(bo, CoTender.class);
        if (bo.getSupplierList() != null) {
            update.setWinningSupplierId(winningId);
        }
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 同步供应商子表；返回中标供应商行 id（无则 null）。supplierList 为 null 时不改子表。
     */
    private Long syncSupplierRows(Long tenderId, List<CoTenderSupplierBo> supplierList) {
        if (supplierList == null) {
            return null;
        }
        List<Long> keepIds = supplierList.stream()
                .map(CoTenderSupplierBo::getId)
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
        LambdaQueryWrapper<CoTenderSupplier> del = Wrappers.lambdaQuery();
        del.eq(CoTenderSupplier::getTenderId, tenderId);
        if (!keepIds.isEmpty()) {
            del.notIn(CoTenderSupplier::getId, keepIds);
        }
        tenderSupplierMapper.delete(del);

        Long winningRowId = null;
        for (CoTenderSupplierBo row : supplierList) {
            row.setTenderId(tenderId);
            CoTenderSupplier entity = MapstructUtils.convert(row, CoTenderSupplier.class);
            if (row.getId() == null) {
                tenderSupplierMapper.insert(entity);
                if (winningRowId == null && Boolean.TRUE.equals(row.getWinningSupplier())) {
                    winningRowId = entity.getId();
                }
            } else {
                tenderSupplierMapper.updateById(entity);
                if (winningRowId == null && Boolean.TRUE.equals(row.getWinningSupplier())) {
                    winningRowId = entity.getId();
                }
            }
        }
        return winningRowId;
    }

    private void validEntityBeforeSave(CoTender entity) {
        // TODO 做一些数据校验,如唯一约束
    }

    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if (isValid) {
            // TODO 做一些业务上的校验,判断是否需要校验
        }
        tenderSupplierMapper.delete(
                Wrappers.<CoTenderSupplier>lambdaQuery().in(CoTenderSupplier::getTenderId, ids));
        clearSupplierFiles(ids);
        return baseMapper.deleteByIds(ids) > 0;
    }

    private void bindSupplierFiles(Long tenderId, List<CoTenderSupplierBo> supplierList) {
        if (tenderId == null || supplierList == null) {
            return;
        }
        jdbcTemplate.update(
            "UPDATE sys_file SET business_type = NULL, business_id = NULL, position = NULL WHERE business_type = ? AND business_id = ?",
            TENDER_BUSINESS_TYPE, tenderId
        );
        for (int i = 0; i < supplierList.size(); i++) {
            CoTenderSupplierBo supplier = supplierList.get(i);
            bindSupplierPositionFiles(tenderId, i, parseFileIds(supplier.getQualificationFileIds()), 1);
            bindSupplierPositionFiles(tenderId, i, parseFileIds(supplier.getBidFileIds()), 2);
        }
    }

    private void bindSupplierPositionFiles(Long tenderId, int supplierIndex, List<Long> ids, int slot) {
        int position = supplierIndex * 10 + slot;
        for (Long id : ids) {
            jdbcTemplate.update(
                "UPDATE sys_file SET business_type = ?, business_id = ?, position = ? WHERE id = ?",
                TENDER_BUSINESS_TYPE, tenderId, position, id
            );
        }
    }

    private void clearSupplierFiles(Collection<Long> tenderIds) {
        if (tenderIds == null || tenderIds.isEmpty()) {
            return;
        }
        String placeholders = tenderIds.stream().map(id -> "?").collect(Collectors.joining(","));
        String sql = "UPDATE sys_file SET business_type = NULL, business_id = NULL, position = NULL WHERE business_type = ? AND business_id IN (" + placeholders + ")";
        List<Object> params = new ArrayList<>();
        params.add(TENDER_BUSINESS_TYPE);
        params.addAll(tenderIds);
        jdbcTemplate.update(sql, params.toArray());
    }

    private List<Long> parseFileIds(List<String> rawIds) {
        if (rawIds == null || rawIds.isEmpty()) {
            return List.of();
        }
        List<Long> ids = new ArrayList<>();
        for (String raw : rawIds) {
            if (StringUtils.isBlank(raw)) {
                continue;
            }
            String[] segments = raw.split(",");
            for (String segment : segments) {
                if (StringUtils.isBlank(segment)) {
                    continue;
                }
                try {
                    ids.add(Long.parseLong(segment.trim()));
                } catch (NumberFormatException ignored) {
                    // ignore illegal id
                }
            }
        }
        return ids;
    }

}
