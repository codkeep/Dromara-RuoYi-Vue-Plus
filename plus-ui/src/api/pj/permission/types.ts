export interface PermissionVO {
  /**
   * 主键ID
   */
  id: string | number;

  /**
   * 权限名称
   */
  name: string;

  /**
   * 权限编码
   */
  code: string;

  /**
   * 权限类型
   */
  type: string | number;

  /**
   * 状态
   */
  status: string | number;

  /**
   * 备注
   */
  remark: string;
}

export interface PermissionQuery extends PageQuery {
  /**
   * 权限名称
   */
  name?: string;

  /**
   * 权限编码
   */
  code?: string;

  /**
   * 权限类型
   */
  type?: string | number;

  /**
   * 状态
   */
  status?: string | number;

  /**
   * 日期范围参数
   */
  params?: any;
}
