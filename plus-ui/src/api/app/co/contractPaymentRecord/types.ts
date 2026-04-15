export interface ContractPaymentRecordVO {
  /**
   * 主键ID
   */
  id: string | number;

  /**
   * 合同ID
   */
  contractId: string | number;

  /**
   * 记录类型 1:收款 2:付款
   */
  recordType: number;

  /**
   * 实际日期
   */
  actualDate: string;

  /**
   * 实际金额(元)
   */
  actualAmount: number;

  /**
   * 收/付款方式字典项ID
   */
  paymentMethodId: string | number;

  /**
   * 凭证号
   */
  voucherNo: string;

  /**
   * 备注
   */
  remark: string;

}

export interface ContractPaymentRecordForm extends BaseEntity {
  /**
   * 主键ID
   */
  id?: string | number;

  /**
   * 合同ID
   */
  contractId?: string | number;

  /**
   * 记录类型 1:收款 2:付款
   */
  recordType?: number;

  /**
   * 实际日期
   */
  actualDate?: string;

  /**
   * 实际金额(元)
   */
  actualAmount?: number;

  /**
   * 收/付款方式字典项ID
   */
  paymentMethodId?: string | number;

  /**
   * 凭证号
   */
  voucherNo?: string;

  /**
   * 备注
   */
  remark?: string;

}

export interface ContractPaymentRecordQuery extends PageQuery {

  /**
   * 合同ID
   */
  contractId?: string | number;

  /**
   * 记录类型 1:收款 2:付款
   */
  recordType?: number;

  /**
   * 实际日期
   */
  actualDate?: string;

  /**
   * 实际金额(元)
   */
  actualAmount?: number;

  /**
   * 收/付款方式字典项ID
   */
  paymentMethodId?: string | number;

  /**
   * 凭证号
   */
  voucherNo?: string;

  /**
   * 日期范围参数
   */
  params?: any;
}
