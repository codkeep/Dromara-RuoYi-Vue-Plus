export interface TenderVO {
  /**
   * 主键ID
   */
  id: string | number;

  /**
   * 项目名称
   */
  projectName: string;

  /**
   * 招标方式字典项ID
   */
  tenderMethodId: string | number;

  /**
   * 附件数量
   */
  attachmentCount: number;

  /**
   * 开标时间
   */
  bidOpenTime: string | number;

  /**
   * 投标开始时间
   */
  bidStartTime: string | number;

  /**
   * 投标结束时间
   */
  bidEndTime: string | number;

  /**
   * 招标要求
   */
  tenderRequirement: string;

  /**
   * 中标供应商ID
   */
  winningSupplierId: string | number;

  /**
   * 中标价格（元）
   */
  winningPrice: number;

  /**
   * 备注
   */
  remark: string;

}

export interface TenderForm extends BaseEntity {
  /**
   * 主键ID
   */
  id?: string | number;

  /**
   * 项目名称
   */
  projectName?: string;

  /**
   * 招标方式字典项ID
   */
  tenderMethodId?: string | number;

  /**
   * 附件数量
   */
  attachmentCount?: number;

  /**
   * 开标时间
   */
  bidOpenTime?: string | number;

  /**
   * 投标开始时间
   */
  bidStartTime?: string | number;

  /**
   * 投标结束时间
   */
  bidEndTime?: string | number;

  /**
   * 招标要求
   */
  tenderRequirement?: string;

  /**
   * 中标供应商ID
   */
  winningSupplierId?: string | number;

  /**
   * 中标价格（元）
   */
  winningPrice?: number;

  /**
   * 备注
   */
  remark?: string;

}

export interface TenderQuery extends PageQuery {

  /**
   * 项目名称
   */
  projectName?: string;

  /**
   * 招标方式字典项ID
   */
  tenderMethodId?: string | number;

  /**
   * 附件数量
   */
  attachmentCount?: number;

  /**
   * 开标时间
   */
  bidOpenTime?: string | number;

  /**
   * 投标开始时间
   */
  bidStartTime?: string | number;

  /**
   * 投标结束时间
   */
  bidEndTime?: string | number;

  /**
   * 招标要求
   */
  tenderRequirement?: string;

  /**
   * 中标供应商ID
   */
  winningSupplierId?: string | number;

  /**
   * 中标价格（元）
   */
  winningPrice?: number;

  /**
   * 日期范围参数
   */
  params?: any;
}
