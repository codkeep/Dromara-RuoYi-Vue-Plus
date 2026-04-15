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
import org.dromara.app.car.domain.bo.CarVehicleBo;
import org.dromara.app.car.domain.vo.CarVehicleVo;
import org.dromara.app.car.domain.CarVehicle;
import org.dromara.app.car.mapper.CarVehicleMapper;
import org.dromara.app.car.service.ICarVehicleService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 车辆主Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class CarVehicleServiceImpl implements ICarVehicleService {

    private final CarVehicleMapper baseMapper;

    /**
     * 查询车辆主
     *
     * @param id 主键
     * @return 车辆主
     */
    @Override
    public CarVehicleVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询车辆主列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 车辆主分页列表
     */
    @Override
    public TableDataInfo<CarVehicleVo> queryPageList(CarVehicleBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<CarVehicle> lqw = buildQueryWrapper(bo);
        Page<CarVehicleVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的车辆主列表
     *
     * @param bo 查询条件
     * @return 车辆主列表
     */
    @Override
    public List<CarVehicleVo> queryList(CarVehicleBo bo) {
        LambdaQueryWrapper<CarVehicle> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<CarVehicle> buildQueryWrapper(CarVehicleBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<CarVehicle> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(CarVehicle::getId);
        lqw.eq(StringUtils.isNotBlank(bo.getPlateNo()), CarVehicle::getPlateNo, bo.getPlateNo());
        lqw.eq(StringUtils.isNotBlank(bo.getBrandModel()), CarVehicle::getBrandModel, bo.getBrandModel());
        lqw.eq(bo.getVehicleTypeId() != null, CarVehicle::getVehicleTypeId, bo.getVehicleTypeId());
        lqw.eq(bo.getFuelTypeId() != null, CarVehicle::getFuelTypeId, bo.getFuelTypeId());
        lqw.eq(bo.getPurchaseDate() != null, CarVehicle::getPurchaseDate, bo.getPurchaseDate());
        lqw.eq(bo.getSeatCount() != null, CarVehicle::getSeatCount, bo.getSeatCount());
        lqw.eq(StringUtils.isNotBlank(bo.getEngineNo()), CarVehicle::getEngineNo, bo.getEngineNo());
        lqw.eq(StringUtils.isNotBlank(bo.getFrameNo()), CarVehicle::getFrameNo, bo.getFrameNo());
        lqw.eq(bo.getUseDeptId() != null, CarVehicle::getUseDeptId, bo.getUseDeptId());
        lqw.eq(bo.getCurrentMileage() != null, CarVehicle::getCurrentMileage, bo.getCurrentMileage());
        lqw.eq(StringUtils.isNotBlank(bo.getInsuranceCompany()), CarVehicle::getInsuranceCompany, bo.getInsuranceCompany());
        lqw.eq(StringUtils.isNotBlank(bo.getInsurancePolicyNo()), CarVehicle::getInsurancePolicyNo, bo.getInsurancePolicyNo());
        lqw.eq(bo.getInsuranceExpireDate() != null, CarVehicle::getInsuranceExpireDate, bo.getInsuranceExpireDate());
        lqw.eq(bo.getAnnualInspectionDate() != null, CarVehicle::getAnnualInspectionDate, bo.getAnnualInspectionDate());
        lqw.eq(bo.getNextAnnualInspectionDate() != null, CarVehicle::getNextAnnualInspectionDate, bo.getNextAnnualInspectionDate());
        lqw.eq(bo.getVehicleStatus() != null, CarVehicle::getVehicleStatus, bo.getVehicleStatus());
        return lqw;
    }

    /**
     * 新增车辆主
     *
     * @param bo 车辆主
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(CarVehicleBo bo) {
        CarVehicle add = MapstructUtils.convert(bo, CarVehicle.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改车辆主
     *
     * @param bo 车辆主
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(CarVehicleBo bo) {
        CarVehicle update = MapstructUtils.convert(bo, CarVehicle.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(CarVehicle entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除车辆主信息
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
