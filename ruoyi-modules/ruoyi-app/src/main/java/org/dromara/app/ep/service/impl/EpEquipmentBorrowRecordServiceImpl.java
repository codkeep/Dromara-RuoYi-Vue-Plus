package org.dromara.app.ep.service.impl;

import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.dromara.app.ep.domain.bo.EpEquipmentBorrowRecordBo;
import org.dromara.app.ep.domain.vo.EpEquipmentBorrowRecordVo;
import org.dromara.app.ep.domain.EpEquipmentBorrowRecord;
import org.dromara.app.ep.mapper.EpEquipmentBorrowRecordMapper;
import org.dromara.app.ep.service.IEpEquipmentBorrowRecordService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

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

    private final EpEquipmentBorrowRecordMapper baseMapper;

    /**
     * 查询资产借用归还记录
     *
     * @param id 主键
     * @return 资产借用归还记录
     */
    @Override
    public EpEquipmentBorrowRecordVo queryById(Long id){
        return baseMapper.selectVoById(id);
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
        return baseMapper.selectVoList(lqw);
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
    public Boolean insertByBo(EpEquipmentBorrowRecordBo bo) {
        EpEquipmentBorrowRecord add = MapstructUtils.convert(bo, EpEquipmentBorrowRecord.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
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
    public Boolean updateByBo(EpEquipmentBorrowRecordBo bo) {
        EpEquipmentBorrowRecord update = MapstructUtils.convert(bo, EpEquipmentBorrowRecord.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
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
}
