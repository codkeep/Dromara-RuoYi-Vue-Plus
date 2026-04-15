export interface TemplateVO {
  /**
   * 主键ID
   */
  id: string | number;

  /**
   * 模板名称
   */
  templateName: string;

  /**
   * 项目类型字典项ID
   */
  projectTypeId: string | number;

  /**
   * 配置编码
   */
  configCode: string;

  /**
   * 模板描述
   */
  templateDesc: string;

  /**
   * 备注
   */
  remark: string;

}

export interface TemplateForm extends BaseEntity {
  /**
   * 主键ID
   */
  id?: string | number;

  /**
   * 模板名称
   */
  templateName?: string;

  /**
   * 项目类型字典项ID
   */
  projectTypeId?: string | number;

  /**
   * 配置编码
   */
  configCode?: string;

  /**
   * 模板描述
   */
  templateDesc?: string;

  /**
   * 备注
   */
  remark?: string;

}

export interface TemplateQuery extends PageQuery {

  /**
   * 模板名称
   */
  templateName?: string;

  /**
   * 项目类型字典项ID
   */
  projectTypeId?: string | number;

  /**
   * 配置编码
   */
  configCode?: string;

  /**
   * 模板描述
   */
  templateDesc?: string;

  /**
   * 日期范围参数
   */
  params?: any;
}
