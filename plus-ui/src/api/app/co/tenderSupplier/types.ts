export interface TenderSupplierVO {
  /**
   * 主键ID
   */
  id: string | number;

  /**
   * 招标ID
   */
  tenderId: string | number;

  /**
   * 供应商名称
   */
  supplierName: string;

  /**
   * 联系人
   */
  contactPerson: string;

  /**
   * 联系电话
   */
  contactPhone: string;

  /**
   * 公司地址
   */
  companyAddress: string;

  /**
   * 报价情况
   */
  quoteInfo: string;

  /**
   * 备注
   */
  remark: string;

}

export interface TenderSupplierForm extends BaseEntity {
  /**
   * 主键ID
   */
  id?: string | number;

  /**
   * 招标ID
   */
  tenderId?: string | number;

  /**
   * 供应商名称
   */
  supplierName?: string;

  /**
   * 联系人
   */
  contactPerson?: string;

  /**
   * 联系电话
   */
  contactPhone?: string;

  /**
   * 公司地址
   */
  companyAddress?: string;

  /**
   * 报价情况
   */
  quoteInfo?: string;

  /**
   * 备注
   */
  remark?: string;

}

export interface TenderSupplierQuery extends PageQuery {

  /**
   * 招标ID
   */
  tenderId?: string | number;

  /**
   * 供应商名称
   */
  supplierName?: string;

  /**
   * 联系人
   */
  contactPerson?: string;

  /**
   * 联系电话
   */
  contactPhone?: string;

  /**
   * 公司地址
   */
  companyAddress?: string;

  /**
   * 报价情况
   */
  quoteInfo?: string;

  /**
   * 日期范围参数
   */
  params?: any;
}
