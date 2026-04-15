export interface ContractVO {
  /**
   * 主键ID
   */
  id: string | number;

  /**
   * 合同类型 1:公司合同 2:分包合同
   */
  contractCategory: number;

  /**
   * 合同名称
   */
  contractName: string;

  /**
   * 合同编号
   */
  contractCode: string;

  /**
   * 相关项目ID
   */
  projectId: string | number;

  /**
   * 结算id
   */
  settlementId: string | number;

  /**
   * 合同类别字典项ID
   */
  contractTypeId: string | number;

  /**
   * 合同总额(元)
   */
  contractAmount: number;

  /**
   * 履约保证金(元)
   */
  performanceBondAmount: number;

  /**
   * 尾款金额(元)
   */
  tailAmount: number;

  /**
   * 尾款比例(%)
   */
  tailRatio: number;

  /**
   * 业主单位ID
   */
  ownerPartyId: string | number;

  /**
   * 业主联系人
   */
  ownerContactPerson: string;

  /**
   * 业主联系电话
   */
  ownerContactPhone: string;

  /**
   * 乙方单位ID
   */
  partyBId: string | number;

  /**
   * 项目资质单位ID
   */
  qualificationPartyId: string | number;

  /**
   * 项目负责人ID
   */
  projectManagerId: string | number;

  /**
   * 签订日期
   */
  signDate: string;

  /**
   * 备注
   */
  remark: string;

}

export interface ContractForm extends BaseEntity {
  /**
   * 主键ID
   */
  id?: string | number;

  /**
   * 合同类型 1:公司合同 2:分包合同
   */
  contractCategory?: number;

  /**
   * 合同名称
   */
  contractName?: string;

  /**
   * 合同编号
   */
  contractCode?: string;

  /**
   * 相关项目ID
   */
  projectId?: string | number;

  /**
   * 结算id
   */
  settlementId?: string | number;

  /**
   * 合同类别字典项ID
   */
  contractTypeId?: string | number;

  /**
   * 合同总额(元)
   */
  contractAmount?: number;

  /**
   * 履约保证金(元)
   */
  performanceBondAmount?: number;

  /**
   * 尾款金额(元)
   */
  tailAmount?: number;

  /**
   * 尾款比例(%)
   */
  tailRatio?: number;

  /**
   * 业主单位ID
   */
  ownerPartyId?: string | number;

  /**
   * 业主联系人
   */
  ownerContactPerson?: string;

  /**
   * 业主联系电话
   */
  ownerContactPhone?: string;

  /**
   * 乙方单位ID
   */
  partyBId?: string | number;

  /**
   * 项目资质单位ID
   */
  qualificationPartyId?: string | number;

  /**
   * 项目负责人ID
   */
  projectManagerId?: string | number;

  /**
   * 签订日期
   */
  signDate?: string;

  /**
   * 备注
   */
  remark?: string;

}

export interface ContractQuery extends PageQuery {

  /**
   * 合同类型 1:公司合同 2:分包合同
   */
  contractCategory?: number;

  /**
   * 合同名称
   */
  contractName?: string;

  /**
   * 合同编号
   */
  contractCode?: string;

  /**
   * 相关项目ID
   */
  projectId?: string | number;

  /**
   * 结算id
   */
  settlementId?: string | number;

  /**
   * 合同类别字典项ID
   */
  contractTypeId?: string | number;

  /**
   * 合同总额(元)
   */
  contractAmount?: number;

  /**
   * 履约保证金(元)
   */
  performanceBondAmount?: number;

  /**
   * 尾款金额(元)
   */
  tailAmount?: number;

  /**
   * 尾款比例(%)
   */
  tailRatio?: number;

  /**
   * 业主单位ID
   */
  ownerPartyId?: string | number;

  /**
   * 业主联系人
   */
  ownerContactPerson?: string;

  /**
   * 业主联系电话
   */
  ownerContactPhone?: string;

  /**
   * 乙方单位ID
   */
  partyBId?: string | number;

  /**
   * 项目资质单位ID
   */
  qualificationPartyId?: string | number;

  /**
   * 项目负责人ID
   */
  projectManagerId?: string | number;

  /**
   * 签订日期
   */
  signDate?: string;

  /**
   * 日期范围参数
   */
  params?: any;
}
