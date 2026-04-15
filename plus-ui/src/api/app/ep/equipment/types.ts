export interface EquipmentVO {
  /**
   * 主键ID
   */
  id: string | number;

  /**
   * 资产编号
   */
  assetCode: string;

  /**
   * 资产名称
   */
  assetName: string;

  /**
   * 资产类别字典项ID
   */
  assetCategoryId: string | number;

  /**
   * 规格型号
   */
  specModel: string;

  /**
   * 购买日期
   */
  purchaseDate: string;

  /**
   * 购入金额(万元)
   */
  purchaseAmount: number;

  /**
   * 原值(万元)
   */
  originalValue: number;

  /**
   * 现值(万元)
   */
  currentValue: number;

  /**
   * 资产状态 1:闲置 2:使用中 3:借用中 4:已报废
   */
  assetStatus: number;

  /**
   * 保管部门ID
   */
  custodyDeptId: string | number;

  /**
   * 保管人ID
   */
  custodianUserId: string | number;

  /**
   * 报废操作人ID
   */
  scrapOperatorUserId: string | number;

  /**
   * 报废原因字典项ID
   */
  scrapReasonId: string | number;

  /**
   * 报废说明
   */
  scrapDesc: string;

  /**
   * 报废时间
   */
  scrapTime: string;

  /**
   * 备注
   */
  remark: string;

}

export interface EquipmentForm extends BaseEntity {
  /**
   * 主键ID
   */
  id?: string | number;

  /**
   * 资产编号
   */
  assetCode?: string;

  /**
   * 资产名称
   */
  assetName?: string;

  /**
   * 资产类别字典项ID
   */
  assetCategoryId?: string | number;

  /**
   * 规格型号
   */
  specModel?: string;

  /**
   * 购买日期
   */
  purchaseDate?: string;

  /**
   * 购入金额(万元)
   */
  purchaseAmount?: number;

  /**
   * 原值(万元)
   */
  originalValue?: number;

  /**
   * 现值(万元)
   */
  currentValue?: number;

  /**
   * 资产状态 1:闲置 2:使用中 3:借用中 4:已报废
   */
  assetStatus?: number;

  /**
   * 保管部门ID
   */
  custodyDeptId?: string | number;

  /**
   * 保管人ID
   */
  custodianUserId?: string | number;

  /**
   * 报废操作人ID
   */
  scrapOperatorUserId?: string | number;

  /**
   * 报废原因字典项ID
   */
  scrapReasonId?: string | number;

  /**
   * 报废说明
   */
  scrapDesc?: string;

  /**
   * 报废时间
   */
  scrapTime?: string;

  /**
   * 备注
   */
  remark?: string;

}

export interface EquipmentQuery extends PageQuery {

  /**
   * 资产编号
   */
  assetCode?: string;

  /**
   * 资产名称
   */
  assetName?: string;

  /**
   * 资产类别字典项ID
   */
  assetCategoryId?: string | number;

  /**
   * 规格型号
   */
  specModel?: string;

  /**
   * 购买日期
   */
  purchaseDate?: string;

  /**
   * 购入金额(万元)
   */
  purchaseAmount?: number;

  /**
   * 原值(万元)
   */
  originalValue?: number;

  /**
   * 现值(万元)
   */
  currentValue?: number;

  /**
   * 资产状态 1:闲置 2:使用中 3:借用中 4:已报废
   */
  assetStatus?: number;

  /**
   * 保管部门ID
   */
  custodyDeptId?: string | number;

  /**
   * 保管人ID
   */
  custodianUserId?: string | number;

  /**
   * 报废操作人ID
   */
  scrapOperatorUserId?: string | number;

  /**
   * 报废原因字典项ID
   */
  scrapReasonId?: string | number;

  /**
   * 报废说明
   */
  scrapDesc?: string;

  /**
   * 报废时间
   */
  scrapTime?: string;

  /**
   * 日期范围参数
   */
  params?: any;
}
