export interface BidVO {
  /**
   * 主键ID
   */
  id: string | number;

  /**
   * 项目名称
   */
  projectName: string;

  /**
   * 项目编号
   */
  projectCode: string;

  /**
   * 招标单位
   */
  tenderUnit: string;

  /**
   * 招标单位联系人
   */
  tenderUnitContactPerson: string;

  /**
   * 招标单位联系电话
   */
  tenderUnitContactPhone: string;

  /**
   * 招标代理机构
   */
  tenderAgency: string;

  /**
   * 招标代理联系人
   */
  tenderAgencyContactPerson: string;

  /**
   * 招标代理电话
   */
  tenderAgencyPhone: string;

  /**
   * 项目负责人ID
   */
  projectManagerId: string | number;

  /**
   * 项目描述
   */
  projectDesc: string;

  /**
   * 报名截止时间
   */
  registrationDeadline: string;

  /**
   * 开标日期
   */
  bidOpenTime: string | number;

  /**
   * 报价情况
   */
  quoteInfo: string;

  /**
   * 投标状态字典项ID
   */
  bidStatusId: string | number;

  /**
   * 保证金金额
   */
  bidBondAmount: string | number;

  /**
   * 保证金形式字典项ID
   */
  bidBondFormId: string | number;

  /**
   * 保证金状态字典项ID
   */
  bidBondStatusId: string | number;

  /**
   * 备注
   */
  remark: string;

}

export interface BidForm extends BaseEntity {
  /**
   * 主键ID
   */
  id?: string | number;

  /**
   * 项目名称
   */
  projectName?: string;

  /**
   * 项目编号
   */
  projectCode?: string;

  /**
   * 招标单位
   */
  tenderUnit?: string;

  /**
   * 招标单位联系人
   */
  tenderUnitContactPerson?: string;

  /**
   * 招标单位联系电话
   */
  tenderUnitContactPhone?: string;

  /**
   * 招标代理机构
   */
  tenderAgency?: string;

  /**
   * 招标代理联系人
   */
  tenderAgencyContactPerson?: string;

  /**
   * 招标代理电话
   */
  tenderAgencyPhone?: string;

  /**
   * 项目负责人ID
   */
  projectManagerId?: string | number;

  /**
   * 项目描述
   */
  projectDesc?: string;

  /**
   * 报名截止时间
   */
  registrationDeadline?: string;

  /**
   * 开标日期
   */
  bidOpenTime?: string | number;

  /**
   * 报价情况
   */
  quoteInfo?: string;

  /**
   * 投标状态字典项ID
   */
  bidStatusId?: string | number;

  /**
   * 保证金金额
   */
  bidBondAmount?: string | number;

  /**
   * 保证金形式字典项ID
   */
  bidBondFormId?: string | number;

  /**
   * 保证金状态字典项ID
   */
  bidBondStatusId?: string | number;

  /**
   * 备注
   */
  remark?: string;

}

export interface BidQuery extends PageQuery {

  /**
   * 项目名称
   */
  projectName?: string;

  /**
   * 项目编号
   */
  projectCode?: string;

  /**
   * 招标单位
   */
  tenderUnit?: string;

  /**
   * 招标单位联系人
   */
  tenderUnitContactPerson?: string;

  /**
   * 招标单位联系电话
   */
  tenderUnitContactPhone?: string;

  /**
   * 招标代理机构
   */
  tenderAgency?: string;

  /**
   * 招标代理联系人
   */
  tenderAgencyContactPerson?: string;

  /**
   * 招标代理电话
   */
  tenderAgencyPhone?: string;

  /**
   * 项目负责人ID
   */
  projectManagerId?: string | number;

  /**
   * 项目描述
   */
  projectDesc?: string;

  /**
   * 报名截止时间
   */
  registrationDeadline?: string;

  /**
   * 开标日期
   */
  bidOpenTime?: string | number;

  /**
   * 报价情况
   */
  quoteInfo?: string;

  /**
   * 投标状态字典项ID
   */
  bidStatusId?: string | number;

  /**
   * 保证金金额
   */
  bidBondAmount?: string | number;

  /**
   * 保证金形式字典项ID
   */
  bidBondFormId?: string | number;

  /**
   * 保证金状态字典项ID
   */
  bidBondStatusId?: string | number;

  /**
   * 日期范围参数
   */
  params?: any;
}
