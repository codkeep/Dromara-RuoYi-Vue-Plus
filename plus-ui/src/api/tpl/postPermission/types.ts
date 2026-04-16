export interface PostPermissionVO {
  /**
   * 主键ID
   */
  id: string | number;

  /**
   * 岗位id
   */
  postId: string | number;

  /**
   * 权限id
   */
  permissionId: string | number;

  /**
   * 权限分类id
   */
  type?: string | number;

  /**
   * 状态 1:正常 0:删除
   */
  state: number;

  /**
   * 创建用户ID
   */
  createUser: number;

  /**
   * 最近更新用户ID
   */
  updateUser: number;

}

export interface PostPermissionForm extends BaseEntity {
  /**
   * 主键ID
   */
  id?: string | number;

  /**
   * 岗位id
   */
  postId?: string | number;

  /**
   * 权限id
   */
  permissionId?: string | number;

  /**
   * 权限分类id
   */
  type?: string | number;

  /**
   * 状态 1:正常 0:删除
   */
  state?: number;

  /**
   * 创建用户ID
   */
  createUser?: number;

  /**
   * 最近更新用户ID
   */
  updateUser?: number;

}

export interface PostPermissionQuery extends PageQuery {

  /**
   * 岗位id
   */
  postId?: string | number;

  /**
   * 权限id
   */
  permissionId?: string | number;

  /**
   * 权限分类id
   */
  type?: string | number;

  /**
   * 状态 1:正常 0:删除
   */
  state?: number;

  /**
   * 创建用户ID
   */
  createUser?: number;

  /**
   * 最近更新用户ID
   */
  updateUser?: number;

  /**
   * 日期范围参数
   */
  params?: any;
}
