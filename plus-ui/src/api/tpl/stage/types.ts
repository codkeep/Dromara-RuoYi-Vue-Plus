export interface StageVO {
  /**
   * 主键ID
   */
  id: string | number;

  /**
   * 模板ID
   */
  templateId: string | number;

  /**
   * 阶段名称
   */
  stageName: string;

  /**
   * 排序
   */
  sortNo: number;

  /**
   * 备注
   */
  remark: string;

}

export interface StageForm extends BaseEntity {
  /**
   * 主键ID
   */
  id?: string | number;

  /**
   * 模板ID
   */
  templateId?: string | number;

  /**
   * 阶段名称
   */
  stageName?: string;

  /**
   * 排序
   */
  sortNo?: number;

  /**
   * 备注
   */
  remark?: string;

}

export interface StageQuery extends PageQuery {

  /**
   * 模板ID
   */
  templateId?: string | number;

  /**
   * 阶段名称
   */
  stageName?: string;

  /**
   * 排序
   */
  sortNo?: number;

  /**
   * 日期范围参数
   */
  params?: any;
}
