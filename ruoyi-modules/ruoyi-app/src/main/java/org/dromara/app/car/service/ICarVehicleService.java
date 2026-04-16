package org.dromara.app.car.service;

import org.dromara.app.car.domain.vo.CarVehicleVo;
import org.dromara.app.car.domain.bo.CarVehicleBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 车辆主Service接口
 *
 * @author Lion Li
 * @date 2026-04-15
 */
public interface ICarVehicleService {

    /**
     * 查询车辆主
     *
     * @param id 主键
     * @return 车辆主
     */
    CarVehicleVo queryById(Long id);

    /**
     * 分页查询车辆主列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 车辆主分页列表
     */
    TableDataInfo<CarVehicleVo> queryPageList(CarVehicleBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的车辆主列表
     *
     * @param bo 查询条件
     * @return 车辆主列表
     */
    List<CarVehicleVo> queryList(CarVehicleBo bo);

    /**
     * 新增车辆主
     *
     * @param bo 车辆主
     * @return 是否新增成功
     */
    Boolean insertByBo(CarVehicleBo bo);

    /**
     * 修改车辆主
     *
     * @param bo 车辆主
     * @return 是否修改成功
     */
    Boolean updateByBo(CarVehicleBo bo);

    /**
     * 校验并批量删除车辆主信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
