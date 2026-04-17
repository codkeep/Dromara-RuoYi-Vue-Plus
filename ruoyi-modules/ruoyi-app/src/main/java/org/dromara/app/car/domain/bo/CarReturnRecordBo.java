package org.dromara.app.car.domain.bo;

import org.dromara.app.car.domain.CarReturnRecord;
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
 * 还车登记业务对象 car_return_record
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = CarReturnRecord.class, reverseConvertGenerate = false)
public class CarReturnRecordBo extends BaseEntity {

    /**
     * 主键ID
     */
    @NotNull(message = "主键ID不能为空", groups = { EditGroup.class })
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
    private String attachmentFileIds;

    /**
     * 损坏描述
     */
    private String damageDesc;

    /**
     * 备注
     */
    private String remark;


}
