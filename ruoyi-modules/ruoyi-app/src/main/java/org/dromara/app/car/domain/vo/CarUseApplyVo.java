package org.dromara.app.car.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.app.car.domain.CarUseApply;
import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;



/**
 * 出车申请视图对象 car_use_apply
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = CarUseApply.class)
public class CarUseApplyVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @ExcelProperty(value = "主键ID")
    private Long id;

    /**
     * 申请编号
     */
    @ExcelProperty(value = "申请编号")
    private String applyNo;

    /**
     * 申请用车单位ID
     */
    @ExcelProperty(value = "申请用车单位ID")
    private Long applyVehicleDeptId;

    private String applyVehicleDeptName;

    /**
     * 申请日期
     */
    @ExcelProperty(value = "申请日期")
    private Date applyDate;

    /**
     * 用车开始时间
     */
    @ExcelProperty(value = "用车开始时间")
    private Date useStartTime;

    /**
     * 用车结束时间
     */
    @ExcelProperty(value = "用车结束时间")
    private Date useEndTime;

    /**
     * 申请人ID
     */
    @ExcelProperty(value = "申请人ID")
    private Long applicantUserId;

    private String applicantUserName;

    /**
     * 申请单位负责人ID
     */
    @ExcelProperty(value = "申请单位负责人ID")
    private Long applyDeptLeaderId;

    private String applyDeptLeaderName;

    /**
     * 分管队领导ID
     */
    @ExcelProperty(value = "分管队领导ID")
    private Long branchLeaderId;

    private String branchLeaderName;

    /**
     * 用车事由
     */
    @ExcelProperty(value = "用车事由")
    private String useReason;

    /**
     * 派车部门ID
     */
    @ExcelProperty(value = "派车部门ID")
    private Long dispatchDeptId;

    private String dispatchDeptName;

    /**
     * 派车部门负责人审批人ID
     */
    @ExcelProperty(value = "派车部门负责人审批人ID")
    private Long dispatchApproverUserId;

    private String dispatchApproverName;

    /**
     * 起止及途经地点
     */
    @ExcelProperty(value = "起止及途经地点")
    private String routeDesc;

    /**
     * 行驶公里数
     */
    @ExcelProperty(value = "行驶公里数")
    private Long plannedMileage;

    /**
     * 车辆ID
     */
    @ExcelProperty(value = "车辆ID")
    private Long vehicleId;

    private String plateNo;

    private String brandModel;

    private Long vehicleTypeId;

    /**
     * 驾驶员ID
     */
    @ExcelProperty(value = "驾驶员ID")
    private Long driverUserId;

    private String driverName;

    private Date createTime;

    /**
     * 申请状态 1:待审批 2:已审批 3:已派车 4:已完成 5:已取消
     */
    @ExcelProperty(value = "申请状态 1:待审批 2:已审批 3:已派车 4:已完成 5:已取消")
    private Long applyStatus;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    private String remark;


}
