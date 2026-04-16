package org.dromara.app.car.domain.bo;

import org.dromara.app.car.domain.CarVehicle;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * 车辆主业务对象 car_vehicle
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = CarVehicle.class, reverseConvertGenerate = false)
public class CarVehicleBo extends BaseEntity {

    /**
     * 主键ID
     */
    @NotNull(message = "主键ID不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 车牌号
     */
    @NotBlank(message = "车牌号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String plateNo;

    /**
     * 品牌型号
     */
    @NotBlank(message = "品牌型号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String brandModel;

    /**
     * 车辆类型字典项ID
     */
    private Long vehicleTypeId;

    /**
     * 燃料类型字典项ID
     */
    private Long fuelTypeId;

    /**
     * 购买日期
     */
    private Date purchaseDate;

    /**
     * 座位数
     */
    private Long seatCount;

    /**
     * 发动机号
     */
    private String engineNo;

    /**
     * 车架号
     */
    private String frameNo;

    /**
     * 使用部门ID
     */
    private Long useDeptId;

    /**
     * 当前里程
     */
    private Long currentMileage;

    /**
     * 保险公司
     */
    private String insuranceCompany;

    /**
     * 保险单号
     */
    private String insurancePolicyNo;

    /**
     * 保险到期日期
     */
    private Date insuranceExpireDate;

    /**
     * 年检日期
     */
    private Date annualInspectionDate;

    /**
     * 下次年检日期
     */
    private Date nextAnnualInspectionDate;

    /**
     * 车辆状态 1:正常 2:使用中 3:维修中 4:停用
     */
    @NotNull(message = "车辆状态 1:正常 2:使用中 3:维修中 4:停用不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long vehicleStatus;

    /**
     * 备注
     */
    private String remark;


}
