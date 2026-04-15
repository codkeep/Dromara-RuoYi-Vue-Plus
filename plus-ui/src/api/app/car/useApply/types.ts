export interface UseApplyVO {
  /**
   * 主键ID
   */
  id: string | number;

  /**
   * 申请编号
   */
  applyNo: string;

  /**
   * 申请用车单位ID
   */
  applyVehicleDeptId: string | number;

  /**
   * 申请日期
   */
  applyDate: string;

  /**
   * 用车开始时间
   */
  useStartTime: string;

  /**
   * 用车结束时间
   */
  useEndTime: string;

  /**
   * 申请人ID
   */
  applicantUserId: string | number;

  /**
   * 申请单位负责人ID
   */
  applyDeptLeaderId: string | number;

  /**
   * 分管队领导ID
   */
  branchLeaderId: string | number;

  /**
   * 用车事由
   */
  useReason: string;

  /**
   * 派车部门ID
   */
  dispatchDeptId: string | number;

  /**
   * 派车部门负责人审批人ID
   */
  dispatchApproverUserId: string | number;

  /**
   * 起止及途经地点
   */
  routeDesc: string;

  /**
   * 行驶公里数
   */
  plannedMileage: number;

  /**
   * 车辆ID
   */
  vehicleId: string | number;

  /**
   * 驾驶员ID
   */
  driverUserId: string | number;

  /**
   * 申请状态 1:待审批 2:已审批 3:已派车 4:已完成 5:已取消
   */
  applyStatus: number;

  /**
   * 备注
   */
  remark: string;

}

export interface UseApplyForm extends BaseEntity {
  /**
   * 主键ID
   */
  id?: string | number;

  /**
   * 申请编号
   */
  applyNo?: string;

  /**
   * 申请用车单位ID
   */
  applyVehicleDeptId?: string | number;

  /**
   * 申请日期
   */
  applyDate?: string;

  /**
   * 用车开始时间
   */
  useStartTime?: string;

  /**
   * 用车结束时间
   */
  useEndTime?: string;

  /**
   * 申请人ID
   */
  applicantUserId?: string | number;

  /**
   * 申请单位负责人ID
   */
  applyDeptLeaderId?: string | number;

  /**
   * 分管队领导ID
   */
  branchLeaderId?: string | number;

  /**
   * 用车事由
   */
  useReason?: string;

  /**
   * 派车部门ID
   */
  dispatchDeptId?: string | number;

  /**
   * 派车部门负责人审批人ID
   */
  dispatchApproverUserId?: string | number;

  /**
   * 起止及途经地点
   */
  routeDesc?: string;

  /**
   * 行驶公里数
   */
  plannedMileage?: number;

  /**
   * 车辆ID
   */
  vehicleId?: string | number;

  /**
   * 驾驶员ID
   */
  driverUserId?: string | number;

  /**
   * 申请状态 1:待审批 2:已审批 3:已派车 4:已完成 5:已取消
   */
  applyStatus?: number;

  /**
   * 备注
   */
  remark?: string;

}

export interface UseApplyQuery extends PageQuery {

  /**
   * 申请编号
   */
  applyNo?: string;

  /**
   * 申请用车单位ID
   */
  applyVehicleDeptId?: string | number;

  /**
   * 申请日期
   */
  applyDate?: string;

  /**
   * 用车开始时间
   */
  useStartTime?: string;

  /**
   * 用车结束时间
   */
  useEndTime?: string;

  /**
   * 申请人ID
   */
  applicantUserId?: string | number;

  /**
   * 申请单位负责人ID
   */
  applyDeptLeaderId?: string | number;

  /**
   * 分管队领导ID
   */
  branchLeaderId?: string | number;

  /**
   * 用车事由
   */
  useReason?: string;

  /**
   * 派车部门ID
   */
  dispatchDeptId?: string | number;

  /**
   * 派车部门负责人审批人ID
   */
  dispatchApproverUserId?: string | number;

  /**
   * 起止及途经地点
   */
  routeDesc?: string;

  /**
   * 行驶公里数
   */
  plannedMileage?: number;

  /**
   * 车辆ID
   */
  vehicleId?: string | number;

  /**
   * 驾驶员ID
   */
  driverUserId?: string | number;

  /**
   * 申请状态 1:待审批 2:已审批 3:已派车 4:已完成 5:已取消
   */
  applyStatus?: number;

  /**
   * 日期范围参数
   */
  params?: any;
}
