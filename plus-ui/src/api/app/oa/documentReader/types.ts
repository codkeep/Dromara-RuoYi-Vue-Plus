export interface DocumentReaderVO {
  /**
   * 主键ID
   */
  id: string | number;

  /**
   * 公文ID
   */
  documentId: string | number;

  /**
   * 可阅读人员ID
   */
  userId: string | number;

  /**
   * 是否已读
   */
  status: number;

  /**
   * 备注
   */
  remark: string;

}

export interface DocumentReaderForm extends BaseEntity {
  /**
   * 主键ID
   */
  id?: string | number;

  /**
   * 公文ID
   */
  documentId?: string | number;

  /**
   * 可阅读人员ID
   */
  userId?: string | number;

  /**
   * 是否已读
   */
  status?: number;

  /**
   * 备注
   */
  remark?: string;

}

export interface DocumentReaderQuery extends PageQuery {

  /**
   * 公文ID
   */
  documentId?: string | number;

  /**
   * 可阅读人员ID
   */
  userId?: string | number;

  /**
   * 是否已读
   */
  status?: number;

  /**
   * 日期范围参数
   */
  params?: any;
}
