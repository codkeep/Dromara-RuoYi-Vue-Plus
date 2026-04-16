export interface UserCertificateVO {
  /**
   * 主键ID
   */
  id: string | number;

  /**
   * 用户ID
   */
  userId: string | number;

  /**
   * 证书名称
   */
  certificateName: string;

  /**
   * 证书类型字典项ID
   */
  certificateTypeId: string | number;

  /**
   * 证书级别字典项ID
   */
  certificateLevelId: string | number;

  /**
   * 证书编号
   */
  certificateNo: string;

  /**
   * 发证机关
   */
  issuingAuthority: string;

  /**
   * 证书有效期类型 1:有固定到期时间 2:长期有效
   */
  validityType: string | number;

  /**
   * 有效期开始时间
   */
  validStartDate: string | number;

  /**
   * 有效期结束时间
   */
  validEndDate: string | number;

  /**
   * 项目使用限制 1:可多项目使用 2:仅限单项目使用
   */
  projectUsageLimit: number;

  /**
   * 备注
   */
  remark: string;

}

export interface UserCertificateForm extends BaseEntity {
  /**
   * 主键ID
   */
  id?: string | number;

  /**
   * 用户ID
   */
  userId?: string | number;

  /**
   * 证书名称
   */
  certificateName?: string;

  /**
   * 证书类型字典项ID
   */
  certificateTypeId?: string | number;

  /**
   * 证书级别字典项ID
   */
  certificateLevelId?: string | number;

  /**
   * 证书编号
   */
  certificateNo?: string;

  /**
   * 发证机关
   */
  issuingAuthority?: string;

  /**
   * 证书有效期类型 1:有固定到期时间 2:长期有效
   */
  validityType?: string | number;

  /**
   * 有效期开始时间
   */
  validStartDate?: string | number;

  /**
   * 有效期结束时间
   */
  validEndDate?: string | number;

  /**
   * 项目使用限制 1:可多项目使用 2:仅限单项目使用
   */
  projectUsageLimit?: number;

  /**
   * 备注
   */
  remark?: string;

}

export interface UserCertificateQuery extends PageQuery {

  /**
   * 用户ID
   */
  userId?: string | number;

  /**
   * 证书名称
   */
  certificateName?: string;

  /**
   * 证书类型字典项ID
   */
  certificateTypeId?: string | number;

  /**
   * 证书级别字典项ID
   */
  certificateLevelId?: string | number;

  /**
   * 证书编号
   */
  certificateNo?: string;

  /**
   * 发证机关
   */
  issuingAuthority?: string;

  /**
   * 证书有效期类型 1:有固定到期时间 2:长期有效
   */
  validityType?: string | number;

  /**
   * 有效期开始时间
   */
  validStartDate?: string | number;

  /**
   * 有效期结束时间
   */
  validEndDate?: string | number;

  /**
   * 项目使用限制 1:可多项目使用 2:仅限单项目使用
   */
  projectUsageLimit?: number;

  /**
   * 日期范围参数
   */
  params?: any;
}
