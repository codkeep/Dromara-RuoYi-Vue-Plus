package org.dromara.app.ep.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.app.ep.domain.EpEquipment;
import org.dromara.app.ep.domain.EpEquipmentBorrowRecord;
import org.dromara.app.ep.domain.bo.EpEquipmentBorrowRecordBo;
import org.dromara.app.ep.domain.vo.EpEquipmentBorrowRecordVo;
import org.dromara.app.ep.mapper.EpEquipmentBorrowRecordMapper;
import org.dromara.app.ep.mapper.EpEquipmentMapper;
import org.dromara.app.ep.service.IEpEquipmentBorrowRecordService;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Collection;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * 资产借用归还记录Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class EpEquipmentBorrowRecordServiceImpl implements IEpEquipmentBorrowRecordService {

    private static final Long BORROWING = 1L;
    private static final Long RETURNED = 2L;
    private static final Long ASSET_IDLE = 1L;
    private static final Long ASSET_IN_USE = 2L;
    private static final Long ASSET_REPAIR = 3L;

    private final EpEquipmentBorrowRecordMapper baseMapper;
    private final EpEquipmentMapper epEquipmentMapper;
    private final JdbcTemplate jdbcTemplate;

    /**
     * 查询资产借用归还记录
     *
     * @param id 主键
     * @return 资产借用归还记录
     */
    @Override
    public EpEquipmentBorrowRecordVo queryById(Long id){
        EpEquipmentBorrowRecordVo vo = baseMapper.selectVoById(id);
        enrichBorrowRecords(vo == null ? Collections.emptyList() : List.of(vo));
        return vo;
    }

    /**
     * 分页查询资产借用归还记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 资产借用归还记录分页列表
     */
    @Override
    public TableDataInfo<EpEquipmentBorrowRecordVo> queryPageList(EpEquipmentBorrowRecordBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<EpEquipmentBorrowRecord> lqw = buildQueryWrapper(bo);
        Page<EpEquipmentBorrowRecordVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        enrichBorrowRecords(result.getRecords());
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的资产借用归还记录列表
     *
     * @param bo 查询条件
     * @return 资产借用归还记录列表
     */
    @Override
    public List<EpEquipmentBorrowRecordVo> queryList(EpEquipmentBorrowRecordBo bo) {
        LambdaQueryWrapper<EpEquipmentBorrowRecord> lqw = buildQueryWrapper(bo);
        List<EpEquipmentBorrowRecordVo> list = baseMapper.selectVoList(lqw);
        enrichBorrowRecords(list);
        return list;
    }

    private LambdaQueryWrapper<EpEquipmentBorrowRecord> buildQueryWrapper(EpEquipmentBorrowRecordBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<EpEquipmentBorrowRecord> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(EpEquipmentBorrowRecord::getId);
        lqw.eq(bo.getAssetId() != null, EpEquipmentBorrowRecord::getAssetId, bo.getAssetId());
        lqw.eq(bo.getBorrowUserId() != null, EpEquipmentBorrowRecord::getBorrowUserId, bo.getBorrowUserId());
        lqw.eq(bo.getBorrowTime() != null, EpEquipmentBorrowRecord::getBorrowTime, bo.getBorrowTime());
        lqw.eq(StringUtils.isNotBlank(bo.getBorrowReason()), EpEquipmentBorrowRecord::getBorrowReason, bo.getBorrowReason());
        lqw.eq(bo.getExpectedReturnDate() != null, EpEquipmentBorrowRecord::getExpectedReturnDate, bo.getExpectedReturnDate());
        lqw.eq(bo.getActualReturnTime() != null, EpEquipmentBorrowRecord::getActualReturnTime, bo.getActualReturnTime());
        lqw.eq(bo.getReturnUserId() != null, EpEquipmentBorrowRecord::getReturnUserId, bo.getReturnUserId());
        lqw.eq(bo.getReturnCondition() != null, EpEquipmentBorrowRecord::getReturnCondition, bo.getReturnCondition());
        lqw.eq(StringUtils.isNotBlank(bo.getReturnDesc()), EpEquipmentBorrowRecord::getReturnDesc, bo.getReturnDesc());
        lqw.eq(bo.getBorrowStatus() != null, EpEquipmentBorrowRecord::getBorrowStatus, bo.getBorrowStatus());
        lqw.eq(bo.getAssetCurrentStatus() != null, EpEquipmentBorrowRecord::getAssetCurrentStatus, bo.getAssetCurrentStatus());
        return lqw;
    }

    /**
     * 新增资产借用归还记录
     *
     * @param bo 资产借用归还记录
     * @return 是否新增成功
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean insertByBo(EpEquipmentBorrowRecordBo bo) {
        EpEquipmentBorrowRecord add = MapstructUtils.convert(bo, EpEquipmentBorrowRecord.class);
        validEntityBeforeSave(add);
        if (add.getBorrowTime() == null) {
            add.setBorrowTime(new java.util.Date());
        }
        if (add.getBorrowStatus() == null) {
            add.setBorrowStatus(BORROWING);
        }
        if (add.getAssetCurrentStatus() == null) {
            EpEquipment equipment = epEquipmentMapper.selectById(add.getAssetId());
            add.setAssetCurrentStatus(equipment == null ? ASSET_IDLE : equipment.getAssetStatus());
        }
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
            markEquipmentAsBorrowed(add.getAssetId());
        }
        return flag;
    }

    /**
     * 修改资产借用归还记录
     *
     * @param bo 资产借用归还记录
     * @return 是否修改成功
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean updateByBo(EpEquipmentBorrowRecordBo bo) {
        EpEquipmentBorrowRecord update = MapstructUtils.convert(bo, EpEquipmentBorrowRecord.class);
        validEntityBeforeSave(update);
        boolean success = baseMapper.updateById(update) > 0;
        if (success && Objects.equals(update.getBorrowStatus(), RETURNED)) {
            updateEquipmentAfterReturn(update);
        }
        return success;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(EpEquipmentBorrowRecord entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除资产借用归还记录信息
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
        return baseMapper.deleteByIds(ids) > 0;
    }

    private void enrichBorrowRecords(List<EpEquipmentBorrowRecordVo> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Set<Long> assetIds = list.stream().map(EpEquipmentBorrowRecordVo::getAssetId).filter(Objects::nonNull).collect(Collectors.toSet());
        Set<Long> userIds = list.stream()
            .flatMap(item -> java.util.stream.Stream.of(item.getBorrowUserId(), item.getReturnUserId()))
            .filter(Objects::nonNull)
            .collect(Collectors.toSet());

        Map<Long, EpEquipment> assetMap = assetIds.isEmpty()
            ? Collections.emptyMap()
            : epEquipmentMapper.selectByIds(assetIds).stream().collect(Collectors.toMap(EpEquipment::getId, item -> item));
        Map<Long, String> userNameMap = loadUserNames(userIds);
        for (EpEquipmentBorrowRecordVo item : list) {
            EpEquipment equipment = assetMap.get(item.getAssetId());
            if (equipment != null) {
                item.setAssetCode(equipment.getAssetCode());
                item.setAssetName(equipment.getAssetName());
            }
            item.setBorrowUserName(userNameMap.getOrDefault(item.getBorrowUserId(), "-"));
            item.setReturnUserName(userNameMap.getOrDefault(item.getReturnUserId(), "-"));
        }
    }

    private Map<Long, String> loadUserNames(Set<Long> userIds) {
        if (userIds == null || userIds.isEmpty()) {
            return Collections.emptyMap();
        }
        String placeholders = userIds.stream().map(id -> "?").collect(Collectors.joining(","));
        List<Map<String, Object>> rows = jdbcTemplate.queryForList(
            "SELECT user_id, nick_name, user_name FROM sys_user WHERE user_id IN (" + placeholders + ")",
            userIds.toArray()
        );
        Map<Long, String> result = new LinkedHashMap<>();
        for (Map<String, Object> row : rows) {
            Object id = row.get("user_id");
            if (id instanceof Number number) {
                String name = row.get("nick_name") == null || StringUtils.isBlank(String.valueOf(row.get("nick_name")))
                    ? String.valueOf(row.get("user_name"))
                    : String.valueOf(row.get("nick_name"));
                result.put(number.longValue(), name);
            }
        }
        return result;
    }

    private void markEquipmentAsBorrowed(Long assetId) {
        if (assetId == null) {
            return;
        }
        EpEquipment equipment = epEquipmentMapper.selectById(assetId);
        if (equipment == null || Objects.equals(equipment.getAssetStatus(), 4L)) {
            return;
        }
        equipment.setAssetStatus(ASSET_IN_USE);
        epEquipmentMapper.updateById(equipment);
    }

    private void updateEquipmentAfterReturn(EpEquipmentBorrowRecord record) {
        if (record == null || record.getAssetId() == null) {
            return;
        }
        EpEquipment equipment = epEquipmentMapper.selectById(record.getAssetId());
        if (equipment == null || Objects.equals(equipment.getAssetStatus(), 4L)) {
            return;
        }
        if (Objects.equals(record.getReturnCondition(), 1L)) {
            equipment.setAssetStatus(ASSET_IDLE);
        } else {
            equipment.setAssetStatus(ASSET_REPAIR);
        }
        epEquipmentMapper.updateById(equipment);
    }
}
