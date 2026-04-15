export interface RelatedPartyVO {
  /**
   * 主键ID
   */
  id: string | number;

  /**
   * 企业名称
   */
  companyName: string;

  /**
   * 企业代码
   */
  companyCode: string;

  /**
   * 企业类型字典项ID
   */
  companyTypeId: string | number;

  /**
   * 企业状态 1:正常 0:停用
   */
  companyStatus: number;

  /**
   * 联系人
   */
  contactPerson: string;

  /**
   * 联系电话
   */
  contactPhone: string;

  /**
   * 电子邮箱
   */
  email: string;

  /**
   * 注册地址
   */
  registerAddress: string;

  /**
   * 业务范围
   */
  businessScope: string;

  /**
   * 备注
   */
  remark: string;

}

export interface RelatedPartyForm extends BaseEntity {
  /**
   * 主键ID
   */
  id?: string | number;

  /**
   * 企业名称
   */
  companyName?: string;

  /**
   * 企业代码
   */
  companyCode?: string;

  /**
   * 企业类型字典项ID
   */
  companyTypeId?: string | number;

  /**
   * 企业状态 1:正常 0:停用
   */
  companyStatus?: number;

  /**
   * 联系人
   */
  contactPerson?: string;

  /**
   * 联系电话
   */
  contactPhone?: string;

  /**
   * 电子邮箱
   */
  email?: string;

  /**
   * 注册地址
   */
  registerAddress?: string;

  /**
   * 业务范围
   */
  businessScope?: string;

  /**
   * 备注
   */
  remark?: string;

}

export interface RelatedPartyQuery extends PageQuery {

  /**
   * 企业名称
   */
  companyName?: string;

  /**
   * 企业代码
   */
  companyCode?: string;

  /**
   * 企业类型字典项ID
   */
  companyTypeId?: string | number;

  /**
   * 企业状态 1:正常 0:停用
   */
  companyStatus?: number;

  /**
   * 联系人
   */
  contactPerson?: string;

  /**
   * 联系电话
   */
  contactPhone?: string;

  /**
   * 电子邮箱
   */
  email?: string;

  /**
   * 注册地址
   */
  registerAddress?: string;

  /**
   * 业务范围
   */
  businessScope?: string;

  /**
   * 日期范围参数
   */
  params?: any;
}
