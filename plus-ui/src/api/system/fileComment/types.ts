export interface FileCommentVO {
  /**
   * 主键ID
   */
  id: string | number;

  /**
   * 父id
   */
  pid: string | number;

  /**
   * 文件id
   */
  fileId: string | number;

  /**
   * 评论
   */
  comment: string;

  /**
   * 备注
   */
  remark: string;

}

export interface FileCommentForm extends BaseEntity {
  /**
   * 主键ID
   */
  id?: string | number;

  /**
   * 父id
   */
  pid?: string | number;

  /**
   * 文件id
   */
  fileId?: string | number;

  /**
   * 评论
   */
  comment?: string;

  /**
   * 备注
   */
  remark?: string;

}

export interface FileCommentQuery extends PageQuery {

  /**
   * 父id
   */
  pid?: string | number;

  /**
   * 文件id
   */
  fileId?: string | number;

  /**
   * 评论
   */
  comment?: string;

  /**
   * 日期范围参数
   */
  params?: any;
}
