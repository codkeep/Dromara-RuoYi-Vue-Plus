package org.dromara.app.car.domain.bo;

import org.dromara.app.car.domain.CarUseApply;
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
 * 出车申请业务对象 car_use_apply
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = CarUseApply.class, reverseConvertGenerate = false)
public class CarUseApplyBo extends BaseEntity {

    /**
     * 主键ID
     */
    @NotNull(message = "主键ID不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 申请编号
     */
    private String applyNo;

    /**
     * 申请用车单位ID
     */
    private Long applyVehicleDeptId;

    /**
     * 申请日期
     */
    private Date applyDate;

    /**
     * 用车开始时间
     */
    private Date useStartTime;

    /**
     * 用车结束时间
     */
    private Date useEndTime;

    /**
     * 申请人ID
     */
    private Long applicantUserId;

    /**
     * 申请单位负责人ID
     */
    private Long applyDeptLeaderId;

    /**
     * 分管队领导ID
     */
    private Long branchLeaderId;

    /**
     * 用车事由
     */
    private String useReason;

    /**
     * 派车部门ID
     */
    private Long dispatchDeptId;

    /**
     * 派车部门负责人审批人ID
     */
    private Long dispatchApproverUserId;

    /**
     * 起止及途经地点
     */
    private String routeDesc;

    /**
     * 行驶公里数
     */
    private Long plannedMileage;

    /**
     * 车辆ID
     */
    private Long vehicleId;

    /**
     * 驾驶员ID
     */
    private Long driverUserId;

    /**
     * 申请状态 1:待审批 2:已审批 3:已派车 4:已完成 5:已取消
     */
    @NotNull(message = "申请状态 1:待审批 2:已审批 3:已派车 4:已完成 5:已取消不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long applyStatus;

    /**
     * 备注
     */
    private String remark;


}
