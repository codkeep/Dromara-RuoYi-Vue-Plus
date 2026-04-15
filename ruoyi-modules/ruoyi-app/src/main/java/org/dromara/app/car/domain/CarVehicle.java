package org.dromara.app.car.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 车辆主对象 car_vehicle
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("car_vehicle")
public class CarVehicle extends TenantEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 车牌号
     */
    private String plateNo;

    /**
     * 品牌型号
     */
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
    private Long vehicleStatus;

    /**
     * 备注
     */
    private String remark;

    /**
     * 版本号
     */
    @Version
    private Long version;

    /**
     * 删除标志（0代表存在 1代表删除）
     */
    @TableLogic
    private String delFlag;


}
