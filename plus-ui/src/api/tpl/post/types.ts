export interface PostVO {
  /**
   * 主键ID
   */
  id: string | number;

  /**
   * 模板ID
   */
  templateId: string | number;

  /**
   * 岗位名称
   */
  postName: string;

  /**
   * 岗位描述
   */
  postDesc: string;

  /**
   * 排序
   */
  sortNo: number;

  /**
   * 备注
   */
  remark: string;

}

export interface PostForm extends BaseEntity {
  /**
   * 主键ID
   */
  id?: string | number;

  /**
   * 模板ID
   */
  templateTypeId?: string | number;

  /**
   * 岗位名称
   */
  postName?: string;

  /**
   * 岗位描述
   */
  postDesc?: string;

  /**
   * 排序
   */
  sortNo?: number;

  /**
   * 备注
   */
  remark?: string;

}

export interface PostQuery extends PageQuery {

  /**
   * 模板ID
   */
  templateTypeId?: string | number;

  /**
   * 岗位名称
   */
  postName?: string;

  /**
   * 岗位描述
   */
  postDesc?: string;

  /**
   * 排序
   */
  sortNo?: number;

  /**
   * 日期范围参数
   */
  params?: any;
}
