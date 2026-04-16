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
import org.dromara.app.ep.domain.bo.EpEquipmentBo;
import org.dromara.app.ep.domain.vo.EpEquipmentVo;
import org.dromara.app.ep.domain.EpEquipment;
import org.dromara.app.ep.mapper.EpEquipmentMapper;
import org.dromara.app.ep.service.IEpEquipmentService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 资产主Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class EpEquipmentServiceImpl implements IEpEquipmentService {

    private final EpEquipmentMapper baseMapper;

    /**
     * 查询资产主
     *
     * @param id 主键
     * @return 资产主
     */
    @Override
    public EpEquipmentVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询资产主列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 资产主分页列表
     */
    @Override
    public TableDataInfo<EpEquipmentVo> queryPageList(EpEquipmentBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<EpEquipment> lqw = buildQueryWrapper(bo);
        Page<EpEquipmentVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的资产主列表
     *
     * @param bo 查询条件
     * @return 资产主列表
     */
    @Override
    public List<EpEquipmentVo> queryList(EpEquipmentBo bo) {
        LambdaQueryWrapper<EpEquipment> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<EpEquipment> buildQueryWrapper(EpEquipmentBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<EpEquipment> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(EpEquipment::getId);
        lqw.eq(StringUtils.isNotBlank(bo.getAssetCode()), EpEquipment::getAssetCode, bo.getAssetCode());
        lqw.like(StringUtils.isNotBlank(bo.getAssetName()), EpEquipment::getAssetName, bo.getAssetName());
        lqw.eq(bo.getAssetCategoryId() != null, EpEquipment::getAssetCategoryId, bo.getAssetCategoryId());
        lqw.eq(StringUtils.isNotBlank(bo.getSpecModel()), EpEquipment::getSpecModel, bo.getSpecModel());
        lqw.eq(bo.getPurchaseDate() != null, EpEquipment::getPurchaseDate, bo.getPurchaseDate());
        lqw.eq(bo.getPurchaseAmount() != null, EpEquipment::getPurchaseAmount, bo.getPurchaseAmount());
        lqw.eq(bo.getOriginalValue() != null, EpEquipment::getOriginalValue, bo.getOriginalValue());
        lqw.eq(bo.getCurrentValue() != null, EpEquipment::getCurrentValue, bo.getCurrentValue());
        lqw.eq(bo.getAssetStatus() != null, EpEquipment::getAssetStatus, bo.getAssetStatus());
        lqw.eq(bo.getCustodyDeptId() != null, EpEquipment::getCustodyDeptId, bo.getCustodyDeptId());
        lqw.eq(bo.getCustodianUserId() != null, EpEquipment::getCustodianUserId, bo.getCustodianUserId());
        lqw.eq(bo.getScrapOperatorUserId() != null, EpEquipment::getScrapOperatorUserId, bo.getScrapOperatorUserId());
        lqw.eq(bo.getScrapReasonId() != null, EpEquipment::getScrapReasonId, bo.getScrapReasonId());
        lqw.eq(StringUtils.isNotBlank(bo.getScrapDesc()), EpEquipment::getScrapDesc, bo.getScrapDesc());
        lqw.eq(bo.getScrapTime() != null, EpEquipment::getScrapTime, bo.getScrapTime());
        return lqw;
    }

    /**
     * 新增资产主
     *
     * @param bo 资产主
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(EpEquipmentBo bo) {
        EpEquipment add = MapstructUtils.convert(bo, EpEquipment.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改资产主
     *
     * @param bo 资产主
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(EpEquipmentBo bo) {
        EpEquipment update = MapstructUtils.convert(bo, EpEquipment.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(EpEquipment entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除资产主信息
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
