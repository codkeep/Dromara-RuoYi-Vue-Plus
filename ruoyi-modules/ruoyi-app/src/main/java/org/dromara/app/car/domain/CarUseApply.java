package org.dromara.app.car.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 出车申请对象 car_use_apply
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("car_use_apply")
public class CarUseApply extends TenantEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id")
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
    private Long applyStatus;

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
