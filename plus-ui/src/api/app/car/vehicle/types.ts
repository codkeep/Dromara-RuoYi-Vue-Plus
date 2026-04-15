export interface VehicleVO {
  /**
   * 主键ID
   */
  id: string | number;

  /**
   * 车牌号
   */
  plateNo: string;

  /**
   * 品牌型号
   */
  brandModel: string;

  /**
   * 车辆类型字典项ID
   */
  vehicleTypeId: string | number;

  /**
   * 燃料类型字典项ID
   */
  fuelTypeId: string | number;

  /**
   * 购买日期
   */
  purchaseDate: string;

  /**
   * 座位数
   */
  seatCount: number;

  /**
   * 发动机号
   */
  engineNo: string;

  /**
   * 车架号
   */
  frameNo: string;

  /**
   * 使用部门ID
   */
  useDeptId: string | number;

  /**
   * 当前里程
   */
  currentMileage: number;

  /**
   * 保险公司
   */
  insuranceCompany: string;

  /**
   * 保险单号
   */
  insurancePolicyNo: string;

  /**
   * 保险到期日期
   */
  insuranceExpireDate: string;

  /**
   * 年检日期
   */
  annualInspectionDate: string;

  /**
   * 下次年检日期
   */
  nextAnnualInspectionDate: string;

  /**
   * 车辆状态 1:正常 2:使用中 3:维修中 4:停用
   */
  vehicleStatus: number;

  /**
   * 备注
   */
  remark: string;

}

export interface VehicleForm extends BaseEntity {
  /**
   * 主键ID
   */
  id?: string | number;

  /**
   * 车牌号
   */
  plateNo?: string;

  /**
   * 品牌型号
   */
  brandModel?: string;

  /**
   * 车辆类型字典项ID
   */
  vehicleTypeId?: string | number;

  /**
   * 燃料类型字典项ID
   */
  fuelTypeId?: string | number;

  /**
   * 购买日期
   */
  purchaseDate?: string;

  /**
   * 座位数
   */
  seatCount?: number;

  /**
   * 发动机号
   */
  engineNo?: string;

  /**
   * 车架号
   */
  frameNo?: string;

  /**
   * 使用部门ID
   */
  useDeptId?: string | number;

  /**
   * 当前里程
   */
  currentMileage?: number;

  /**
   * 保险公司
   */
  insuranceCompany?: string;

  /**
   * 保险单号
   */
  insurancePolicyNo?: string;

  /**
   * 保险到期日期
   */
  insuranceExpireDate?: string;

  /**
   * 年检日期
   */
  annualInspectionDate?: string;

  /**
   * 下次年检日期
   */
  nextAnnualInspectionDate?: string;

  /**
   * 车辆状态 1:正常 2:使用中 3:维修中 4:停用
   */
  vehicleStatus?: number;

  /**
   * 备注
   */
  remark?: string;

}

export interface VehicleQuery extends PageQuery {

  /**
   * 车牌号
   */
  plateNo?: string;

  /**
   * 品牌型号
   */
  brandModel?: string;

  /**
   * 车辆类型字典项ID
   */
  vehicleTypeId?: string | number;

  /**
   * 燃料类型字典项ID
   */
  fuelTypeId?: string | number;

  /**
   * 购买日期
   */
  purchaseDate?: string;

  /**
   * 座位数
   */
  seatCount?: number;

  /**
   * 发动机号
   */
  engineNo?: string;

  /**
   * 车架号
   */
  frameNo?: string;

  /**
   * 使用部门ID
   */
  useDeptId?: string | number;

  /**
   * 当前里程
   */
  currentMileage?: number;

  /**
   * 保险公司
   */
  insuranceCompany?: string;

  /**
   * 保险单号
   */
  insurancePolicyNo?: string;

  /**
   * 保险到期日期
   */
  insuranceExpireDate?: string;

  /**
   * 年检日期
   */
  annualInspectionDate?: string;

  /**
   * 下次年检日期
   */
  nextAnnualInspectionDate?: string;

  /**
   * 车辆状态 1:正常 2:使用中 3:维修中 4:停用
   */
  vehicleStatus?: number;

  /**
   * 日期范围参数
   */
  params?: any;
}
