export interface TypeVO {
  /**
   * 主键ID
   */
  id: string | number;

  /**
   * 类型名称
   */
  typeName: string;

  /**
   * 配置编码
   */
  configCode: string;

  /**
   * 状态
   */
  status: number;

  /**
   * 备注
   */
  remark: string;

}

export interface TypeForm extends BaseEntity {
  /**
   * 主键ID
   */
  id?: string | number;

  /**
   * 类型名称
   */
  typeName?: string;

  /**
   * 配置编码
   */
  configCode?: string;

  /**
   * 状态
   */
  status?: number;

  /**
   * 备注
   */
  remark?: string;

}

export interface TypeQuery extends PageQuery {

  /**
   * 类型名称
   */
  typeName?: string;

  /**
   * 配置编码
   */
  configCode?: string;

  /**
   * 状态
   */
  status?: number;

  /**
   * 日期范围参数
   */
  params?: any;
}
