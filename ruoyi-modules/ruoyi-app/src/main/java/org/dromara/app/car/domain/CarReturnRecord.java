package org.dromara.app.car.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 还车登记对象 car_return_record
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("car_return_record")
public class CarReturnRecord extends TenantEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 出车申请ID
     */
    private Long applyId;

    /**
     * 申请编号
     */
    private String applyNo;

    /**
     * 车辆ID
     */
    private Long vehicleId;

    /**
     * 驾驶员ID
     */
    private Long driverUserId;

    /**
     * 实际还车时间
     */
    private Date actualReturnTime;

    /**
     * 实际行驶里程
     */
    private Long actualMileage;

    /**
     * 过路费(元)
     */
    private Long tollFee;

    /**
     * 停车费(元)
     */
    private Long parkingFee;

    /**
     * 维修费用(元)
     */
    private Long maintenanceFee;

    /**
     * 洗车费用(元)
     */
    private Long carWashFee;

    /**
     * 其他费用(元)
     */
    private Long otherFee;

    /**
     * 其他费用备注
     */
    private String otherFeeRemark;

    /**
     * 总费用(元)
     */
    private Long totalFee;

    /**
     * 车辆状况字典项ID
     */
    private Long vehicleConditionId;

    /**
     * 还车人ID
     */
    private Long returnUserId;

    /**
     * 附件文件ID串
     */
    @TableField(exist = false)
    private String attachmentFileIds;

    /**
     * 损坏描述
     */
    private String damageDesc;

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
