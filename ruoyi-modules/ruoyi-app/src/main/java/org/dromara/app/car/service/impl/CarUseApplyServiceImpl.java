package org.dromara.app.car.service.impl;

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
import org.dromara.app.car.domain.bo.CarUseApplyBo;
import org.dromara.app.car.domain.vo.CarUseApplyVo;
import org.dromara.app.car.domain.CarUseApply;
import org.dromara.app.car.mapper.CarUseApplyMapper;
import org.dromara.app.car.service.ICarUseApplyService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 出车申请Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class CarUseApplyServiceImpl implements ICarUseApplyService {

    private final CarUseApplyMapper baseMapper;

    /**
     * 查询出车申请
     *
     * @param id 主键
     * @return 出车申请
     */
    @Override
    public CarUseApplyVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询出车申请列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 出车申请分页列表
     */
    @Override
    public TableDataInfo<CarUseApplyVo> queryPageList(CarUseApplyBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<CarUseApply> lqw = buildQueryWrapper(bo);
        Page<CarUseApplyVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的出车申请列表
     *
     * @param bo 查询条件
     * @return 出车申请列表
     */
    @Override
    public List<CarUseApplyVo> queryList(CarUseApplyBo bo) {
        LambdaQueryWrapper<CarUseApply> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<CarUseApply> buildQueryWrapper(CarUseApplyBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<CarUseApply> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(CarUseApply::getId);
        lqw.eq(StringUtils.isNotBlank(bo.getApplyNo()), CarUseApply::getApplyNo, bo.getApplyNo());
        lqw.eq(bo.getApplyVehicleDeptId() != null, CarUseApply::getApplyVehicleDeptId, bo.getApplyVehicleDeptId());
        lqw.eq(bo.getApplyDate() != null, CarUseApply::getApplyDate, bo.getApplyDate());
        lqw.eq(bo.getUseStartTime() != null, CarUseApply::getUseStartTime, bo.getUseStartTime());
        lqw.eq(bo.getUseEndTime() != null, CarUseApply::getUseEndTime, bo.getUseEndTime());
        lqw.eq(bo.getApplicantUserId() != null, CarUseApply::getApplicantUserId, bo.getApplicantUserId());
        lqw.eq(bo.getApplyDeptLeaderId() != null, CarUseApply::getApplyDeptLeaderId, bo.getApplyDeptLeaderId());
        lqw.eq(bo.getBranchLeaderId() != null, CarUseApply::getBranchLeaderId, bo.getBranchLeaderId());
        lqw.eq(StringUtils.isNotBlank(bo.getUseReason()), CarUseApply::getUseReason, bo.getUseReason());
        lqw.eq(bo.getDispatchDeptId() != null, CarUseApply::getDispatchDeptId, bo.getDispatchDeptId());
        lqw.eq(bo.getDispatchApproverUserId() != null, CarUseApply::getDispatchApproverUserId, bo.getDispatchApproverUserId());
        lqw.eq(StringUtils.isNotBlank(bo.getRouteDesc()), CarUseApply::getRouteDesc, bo.getRouteDesc());
        lqw.eq(bo.getPlannedMileage() != null, CarUseApply::getPlannedMileage, bo.getPlannedMileage());
        lqw.eq(bo.getVehicleId() != null, CarUseApply::getVehicleId, bo.getVehicleId());
        lqw.eq(bo.getDriverUserId() != null, CarUseApply::getDriverUserId, bo.getDriverUserId());
        lqw.eq(bo.getApplyStatus() != null, CarUseApply::getApplyStatus, bo.getApplyStatus());
        return lqw;
    }

    /**
     * 新增出车申请
     *
     * @param bo 出车申请
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(CarUseApplyBo bo) {
        CarUseApply add = MapstructUtils.convert(bo, CarUseApply.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改出车申请
     *
     * @param bo 出车申请
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(CarUseApplyBo bo) {
        CarUseApply update = MapstructUtils.convert(bo, CarUseApply.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(CarUseApply entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除出车申请信息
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
