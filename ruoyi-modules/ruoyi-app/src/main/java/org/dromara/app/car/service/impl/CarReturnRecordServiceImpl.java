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
import org.dromara.app.car.domain.bo.CarReturnRecordBo;
import org.dromara.app.car.domain.vo.CarReturnRecordVo;
import org.dromara.app.car.domain.CarReturnRecord;
import org.dromara.app.car.mapper.CarReturnRecordMapper;
import org.dromara.app.car.service.ICarReturnRecordService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 还车登记Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class CarReturnRecordServiceImpl implements ICarReturnRecordService {

    private final CarReturnRecordMapper baseMapper;

    /**
     * 查询还车登记
     *
     * @param id 主键
     * @return 还车登记
     */
    @Override
    public CarReturnRecordVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询还车登记列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 还车登记分页列表
     */
    @Override
    public TableDataInfo<CarReturnRecordVo> queryPageList(CarReturnRecordBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<CarReturnRecord> lqw = buildQueryWrapper(bo);
        Page<CarReturnRecordVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的还车登记列表
     *
     * @param bo 查询条件
     * @return 还车登记列表
     */
    @Override
    public List<CarReturnRecordVo> queryList(CarReturnRecordBo bo) {
        LambdaQueryWrapper<CarReturnRecord> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<CarReturnRecord> buildQueryWrapper(CarReturnRecordBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<CarReturnRecord> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(CarReturnRecord::getId);
        lqw.eq(bo.getApplyId() != null, CarReturnRecord::getApplyId, bo.getApplyId());
        lqw.eq(StringUtils.isNotBlank(bo.getApplyNo()), CarReturnRecord::getApplyNo, bo.getApplyNo());
        lqw.eq(bo.getVehicleId() != null, CarReturnRecord::getVehicleId, bo.getVehicleId());
        lqw.eq(bo.getDriverUserId() != null, CarReturnRecord::getDriverUserId, bo.getDriverUserId());
        lqw.eq(bo.getActualReturnTime() != null, CarReturnRecord::getActualReturnTime, bo.getActualReturnTime());
        lqw.eq(bo.getActualMileage() != null, CarReturnRecord::getActualMileage, bo.getActualMileage());
        lqw.eq(bo.getTollFee() != null, CarReturnRecord::getTollFee, bo.getTollFee());
        lqw.eq(bo.getParkingFee() != null, CarReturnRecord::getParkingFee, bo.getParkingFee());
        lqw.eq(bo.getMaintenanceFee() != null, CarReturnRecord::getMaintenanceFee, bo.getMaintenanceFee());
        lqw.eq(bo.getCarWashFee() != null, CarReturnRecord::getCarWashFee, bo.getCarWashFee());
        lqw.eq(bo.getOtherFee() != null, CarReturnRecord::getOtherFee, bo.getOtherFee());
        lqw.eq(StringUtils.isNotBlank(bo.getOtherFeeRemark()), CarReturnRecord::getOtherFeeRemark, bo.getOtherFeeRemark());
        lqw.eq(bo.getTotalFee() != null, CarReturnRecord::getTotalFee, bo.getTotalFee());
        lqw.eq(bo.getVehicleConditionId() != null, CarReturnRecord::getVehicleConditionId, bo.getVehicleConditionId());
        lqw.eq(bo.getReturnUserId() != null, CarReturnRecord::getReturnUserId, bo.getReturnUserId());
        lqw.eq(StringUtils.isNotBlank(bo.getDamageDesc()), CarReturnRecord::getDamageDesc, bo.getDamageDesc());
        return lqw;
    }

    /**
     * 新增还车登记
     *
     * @param bo 还车登记
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(CarReturnRecordBo bo) {
        CarReturnRecord add = MapstructUtils.convert(bo, CarReturnRecord.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改还车登记
     *
     * @param bo 还车登记
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(CarReturnRecordBo bo) {
        CarReturnRecord update = MapstructUtils.convert(bo, CarReturnRecord.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(CarReturnRecord entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除还车登记信息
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
