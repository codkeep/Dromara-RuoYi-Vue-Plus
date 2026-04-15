export interface ReturnRecordVO {
  /**
   * 主键ID
   */
  id: string | number;

  /**
   * 出车申请ID
   */
  applyId: string | number;

  /**
   * 申请编号
   */
  applyNo: string;

  /**
   * 车辆ID
   */
  vehicleId: string | number;

  /**
   * 驾驶员ID
   */
  driverUserId: string | number;

  /**
   * 实际还车时间
   */
  actualReturnTime: string;

  /**
   * 实际行驶里程
   */
  actualMileage: number;

  /**
   * 过路费(元)
   */
  tollFee: number;

  /**
   * 停车费(元)
   */
  parkingFee: number;

  /**
   * 维修费用(元)
   */
  maintenanceFee: number;

  /**
   * 洗车费用(元)
   */
  carWashFee: number;

  /**
   * 其他费用(元)
   */
  otherFee: number;

  /**
   * 其他费用备注
   */
  otherFeeRemark: string;

  /**
   * 总费用(元)
   */
  totalFee: number;

  /**
   * 车辆状况字典项ID
   */
  vehicleConditionId: string | number;

  /**
   * 还车人ID
   */
  returnUserId: string | number;

  /**
   * 损坏描述
   */
  damageDesc: string;

  /**
   * 备注
   */
  remark: string;

}

export interface ReturnRecordForm extends BaseEntity {
  /**
   * 主键ID
   */
  id?: string | number;

  /**
   * 出车申请ID
   */
  applyId?: string | number;

  /**
   * 申请编号
   */
  applyNo?: string;

  /**
   * 车辆ID
   */
  vehicleId?: string | number;

  /**
   * 驾驶员ID
   */
  driverUserId?: string | number;

  /**
   * 实际还车时间
   */
  actualReturnTime?: string;

  /**
   * 实际行驶里程
   */
  actualMileage?: number;

  /**
   * 过路费(元)
   */
  tollFee?: number;

  /**
   * 停车费(元)
   */
  parkingFee?: number;

  /**
   * 维修费用(元)
   */
  maintenanceFee?: number;

  /**
   * 洗车费用(元)
   */
  carWashFee?: number;

  /**
   * 其他费用(元)
   */
  otherFee?: number;

  /**
   * 其他费用备注
   */
  otherFeeRemark?: string;

  /**
   * 总费用(元)
   */
  totalFee?: number;

  /**
   * 车辆状况字典项ID
   */
  vehicleConditionId?: string | number;

  /**
   * 还车人ID
   */
  returnUserId?: string | number;

  /**
   * 损坏描述
   */
  damageDesc?: string;

  /**
   * 备注
   */
  remark?: string;

}

export interface ReturnRecordQuery extends PageQuery {

  /**
   * 出车申请ID
   */
  applyId?: string | number;

  /**
   * 申请编号
   */
  applyNo?: string;

  /**
   * 车辆ID
   */
  vehicleId?: string | number;

  /**
   * 驾驶员ID
   */
  driverUserId?: string | number;

  /**
   * 实际还车时间
   */
  actualReturnTime?: string;

  /**
   * 实际行驶里程
   */
  actualMileage?: number;

  /**
   * 过路费(元)
   */
  tollFee?: number;

  /**
   * 停车费(元)
   */
  parkingFee?: number;

  /**
   * 维修费用(元)
   */
  maintenanceFee?: number;

  /**
   * 洗车费用(元)
   */
  carWashFee?: number;

  /**
   * 其他费用(元)
   */
  otherFee?: number;

  /**
   * 其他费用备注
   */
  otherFeeRemark?: string;

  /**
   * 总费用(元)
   */
  totalFee?: number;

  /**
   * 车辆状况字典项ID
   */
  vehicleConditionId?: string | number;

  /**
   * 还车人ID
   */
  returnUserId?: string | number;

  /**
   * 损坏描述
   */
  damageDesc?: string;

  /**
   * 日期范围参数
   */
  params?: any;
}
