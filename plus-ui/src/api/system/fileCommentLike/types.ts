export interface FileCommentLikeVO {
  /**
   * 主键ID
   */
  id: string | number;

  /**
   * 用户id
   */
  userId: string | number;

  /**
   * 评论id
   */
  commentId: string | number;

  /**
   * 备注
   */
  remark: string;

}

export interface FileCommentLikeForm extends BaseEntity {
  /**
   * 主键ID
   */
  id?: string | number;

  /**
   * 用户id
   */
  userId?: string | number;

  /**
   * 评论id
   */
  commentId?: string | number;

  /**
   * 备注
   */
  remark?: string;

}

export interface FileCommentLikeQuery extends PageQuery {

  /**
   * 用户id
   */
  userId?: string | number;

  /**
   * 评论id
   */
  commentId?: string | number;

  /**
   * 日期范围参数
   */
  params?: any;
}
