package org.dromara.app.co.service.impl;

import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.dromara.app.co.domain.bo.CoBidBo;
import org.dromara.app.co.domain.vo.CoBidSummaryVo;
import org.dromara.app.co.domain.vo.CoBidVo;
import org.dromara.app.co.domain.CoBid;
import org.dromara.app.co.mapper.CoBidMapper;
import org.dromara.app.co.service.ICoBidService;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Collection;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 投标主Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class CoBidServiceImpl implements ICoBidService {

    private static final Long BID_STATUS_UNKNOWN = 0L;
    private static final Long BID_STATUS_NOT_WON = 1L;
    private static final Long BID_STATUS_WON = 2L;
    private static final Pattern AMOUNT_PATTERN = Pattern.compile("(\\d+(?:\\.\\d+)?)");
    private static final String BID_BUSINESS_TYPE = "co_bid";
    private static final int BID_FILE_POSITION = 1;

    private final CoBidMapper baseMapper;
    private final JdbcTemplate jdbcTemplate;

    /**
     * 查询投标主
     *
     * @param id 主键
     * @return 投标主
     */
    @Override
    public CoBidVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询投标主列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 投标主分页列表
     */
    @Override
    public TableDataInfo<CoBidVo> queryPageList(CoBidBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<CoBid> lqw = buildQueryWrapper(bo);
        Page<CoBidVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的投标主列表
     *
     * @param bo 查询条件
     * @return 投标主列表
     */
    @Override
    public List<CoBidVo> queryList(CoBidBo bo) {
        LambdaQueryWrapper<CoBid> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    @Override
    public CoBidSummaryVo querySummary(CoBidBo bo) {
        LambdaQueryWrapper<CoBid> lqw = buildQueryWrapper(bo);
        List<CoBid> list = baseMapper.selectList(lqw);
        CoBidSummaryVo summary = new CoBidSummaryVo();
        summary.setTotalCount((long) list.size());
        summary.setWonAmountTotal(BigDecimal.ZERO);
        for (CoBid item : list) {
            Long bidStatusId = item.getBidStatusId();
            if (!isWonStatus(bidStatusId)) {
                summary.setActiveCount(summary.getActiveCount() + 1);
            }
            if (bidStatusId == null || BID_STATUS_UNKNOWN.equals(bidStatusId)) {
                summary.setProgressingCount(summary.getProgressingCount() + 1);
            }
            if (isWonStatus(bidStatusId)) {
                summary.setWonCount(summary.getWonCount() + 1);
                summary.setWonAmountTotal(summary.getWonAmountTotal().add(extractAmount(item.getQuoteInfo())));
            }
        }
        return summary;
    }

    private LambdaQueryWrapper<CoBid> buildQueryWrapper(CoBidBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<CoBid> lqw = Wrappers.lambdaQuery();
        lqw.orderByDesc(CoBid::getId);
        lqw.like(StringUtils.isNotBlank(bo.getProjectName()), CoBid::getProjectName, bo.getProjectName());
        lqw.like(StringUtils.isNotBlank(bo.getProjectCode()), CoBid::getProjectCode, bo.getProjectCode());
        lqw.like(StringUtils.isNotBlank(bo.getTenderUnit()), CoBid::getTenderUnit, bo.getTenderUnit());
        lqw.like(StringUtils.isNotBlank(bo.getTenderUnitContactPerson()), CoBid::getTenderUnitContactPerson, bo.getTenderUnitContactPerson());
        lqw.like(StringUtils.isNotBlank(bo.getTenderUnitContactPhone()), CoBid::getTenderUnitContactPhone, bo.getTenderUnitContactPhone());
        lqw.like(StringUtils.isNotBlank(bo.getTenderAgency()), CoBid::getTenderAgency, bo.getTenderAgency());
        lqw.like(StringUtils.isNotBlank(bo.getTenderAgencyContactPerson()), CoBid::getTenderAgencyContactPerson, bo.getTenderAgencyContactPerson());
        lqw.like(StringUtils.isNotBlank(bo.getTenderAgencyPhone()), CoBid::getTenderAgencyPhone, bo.getTenderAgencyPhone());
        lqw.eq(bo.getProjectManagerId() != null, CoBid::getProjectManagerId, bo.getProjectManagerId());
        lqw.like(StringUtils.isNotBlank(bo.getProjectDesc()), CoBid::getProjectDesc, bo.getProjectDesc());
        lqw.eq(bo.getRegistrationDeadline() != null, CoBid::getRegistrationDeadline, bo.getRegistrationDeadline());
        lqw.eq(bo.getBidOpenTime() != null, CoBid::getBidOpenTime, bo.getBidOpenTime());
        lqw.like(StringUtils.isNotBlank(bo.getQuoteInfo()), CoBid::getQuoteInfo, bo.getQuoteInfo());
        lqw.eq(bo.getBidStatusId() != null, CoBid::getBidStatusId, bo.getBidStatusId());
        lqw.eq(bo.getBidBondAmount() != null, CoBid::getBidBondAmount, bo.getBidBondAmount());
        lqw.eq(bo.getBidBondFormId() != null, CoBid::getBidBondFormId, bo.getBidBondFormId());
        lqw.eq(bo.getBidBondStatusId() != null, CoBid::getBidBondStatusId, bo.getBidBondStatusId());
        applyBidOpenTimeRangeFilter(lqw, params);
        return lqw;
    }

    private void applyBidOpenTimeRangeFilter(LambdaQueryWrapper<CoBid> lqw, Map<String, Object> params) {
        if (params == null || params.isEmpty()) {
            return;
        }
        Date beginBidOpenTime = parseParamDate(params.get("beginBidOpenTime"));
        Date endBidOpenTime = parseParamDate(params.get("endBidOpenTime"));
        if (beginBidOpenTime != null) {
            lqw.ge(CoBid::getBidOpenTime, beginBidOpenTime);
        }
        if (endBidOpenTime != null) {
            lqw.le(CoBid::getBidOpenTime, endBidOpenTime);
        }
    }

    private Date parseParamDate(Object value) {
        if (value instanceof Date date) {
            return date;
        }
        if (value instanceof String str && StringUtils.isNotBlank(str)) {
            try {
                return java.sql.Timestamp.valueOf(str.replace("T", " "));
            } catch (IllegalArgumentException ignored) {
                return null;
            }
        }
        return null;
    }

    /**
     * 新增投标主
     *
     * @param bo 投标主
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(CoBidBo bo) {
        CoBid add = MapstructUtils.convert(bo, CoBid.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
            bindBidFiles(add.getId(), bo.getAttachmentOssIds());
        }
        return flag;
    }

    /**
     * 修改投标主
     *
     * @param bo 投标主
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(CoBidBo bo) {
        CoBid update = MapstructUtils.convert(bo, CoBid.class);
        validEntityBeforeSave(update);
        boolean updated = baseMapper.updateById(update) > 0;
        if (updated) {
            bindBidFiles(bo.getId(), bo.getAttachmentOssIds());
        }
        return updated;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(CoBid entity){
        if (entity.getRegistrationDeadline() != null && entity.getBidOpenTime() != null
            && entity.getRegistrationDeadline().after(entity.getBidOpenTime())) {
            throw new ServiceException("报名截止时间不能晚于开标日期");
        }
    }

    /**
     * 校验并批量删除投标主信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        clearBidFiles(ids);
        return baseMapper.deleteByIds(ids) > 0;
    }

    private boolean isWonStatus(Long bidStatusId) {
        return BID_STATUS_WON.equals(bidStatusId);
    }

    private BigDecimal extractAmount(String text) {
        if (StringUtils.isBlank(text)) {
            return BigDecimal.ZERO;
        }
        Matcher matcher = AMOUNT_PATTERN.matcher(text.replace(",", ""));
        if (!matcher.find()) {
            return BigDecimal.ZERO;
        }
        try {
            return new BigDecimal(matcher.group(1));
        } catch (NumberFormatException ex) {
            return BigDecimal.ZERO;
        }
    }

    private void bindBidFiles(Long bidId, String attachmentOssIds) {
        if (bidId == null) {
            return;
        }
        jdbcTemplate.update(
            "UPDATE sys_file SET business_type = NULL, business_id = NULL, position = NULL WHERE business_type = ? AND business_id = ?",
            BID_BUSINESS_TYPE, bidId
        );
        for (Long fileId : parseFileIds(attachmentOssIds)) {
            jdbcTemplate.update(
                "UPDATE sys_file SET business_type = ?, business_id = ?, position = ? WHERE id = ?",
                BID_BUSINESS_TYPE, bidId, BID_FILE_POSITION, fileId
            );
        }
    }

    private void clearBidFiles(Collection<Long> bidIds) {
        if (bidIds == null || bidIds.isEmpty()) {
            return;
        }
        String placeholders = bidIds.stream().map(id -> "?").collect(java.util.stream.Collectors.joining(","));
        java.util.List<Object> params = new java.util.ArrayList<>();
        params.add(BID_BUSINESS_TYPE);
        params.addAll(bidIds);
        jdbcTemplate.update(
            "UPDATE sys_file SET business_type = NULL, business_id = NULL, position = NULL WHERE business_type = ? AND business_id IN (" + placeholders + ")",
            params.toArray()
        );
    }

    private List<Long> parseFileIds(String rawIds) {
        if (StringUtils.isBlank(rawIds)) {
            return List.of();
        }
        List<Long> ids = new java.util.ArrayList<>();
        for (String segment : rawIds.split(",")) {
            if (StringUtils.isBlank(segment)) {
                continue;
            }
            try {
                ids.add(Long.parseLong(segment.trim()));
            } catch (NumberFormatException ignored) {
                // ignore illegal id
            }
        }
        return ids;
    }
}
