export interface DocumentVO {
  /**
   * 主键ID
   */
  id: string | number;

  /**
   * 公文标题
   */
  documentTitle: string;

  /**
   * 公文类型字典项ID
   */
  documentTypeId: string | number;

  /**
   * 公文来源字典项ID
   */
  documentSourceId: string | number;

  /**
   * 发文部门ID
   */
  sendDeptId: string | number;

  /**
   * 紧急程度字典项ID
   */
  urgencyLevelId: string | number;

  /**
   * 密级字典项ID
   */
  secretLevelId: string | number;

  /**
   * 是否回执 0:否 1:是
   */
  isRecall: number;

  /**
   * 发布日期
   */
  publishDate: string;

  /**
   * 文档编号
   */
  documentNo: string;

  /**
   * 公文内容
   */
  documentContent: string;

  /**
   * 附件文件ID串
   */
  attachmentOssIds: string;

  /**
   * 可阅读人员ID列表
   */
  readerUserIds: Array<string | number>;

  /**
   * 可阅读人员名称
   */
  readerUserNames: string;

  /**
   * 拟稿人
   */
  drafterName: string;

  /**
   * 发文部门名称
   */
  sendDeptName: string;

  /**
   * 回执状态
   */
  recallStatus: number;

  /**
   * 回执状态名称
   */
  recallStatusName: string;

  /**
   * 创建时间
   */
  createTime: string;

  /**
   * 创建人
   */
  createBy: string | number;

  /**
   * 备注
   */
  remark: string;

}

export interface DocumentForm extends BaseEntity {
  /**
   * 主键ID
   */
  id?: string | number;

  /**
   * 公文标题
   */
  documentTitle?: string;

  /**
   * 公文类型字典项ID
   */
  documentTypeId?: string | number;

  /**
   * 公文来源字典项ID
   */
  documentSourceId?: string | number;

  /**
   * 发文部门ID
   */
  sendDeptId?: string | number;

  /**
   * 紧急程度字典项ID
   */
  urgencyLevelId?: string | number;

  /**
   * 密级字典项ID
   */
  secretLevelId?: string | number;

  /**
   * 是否回执 0:否 1:是
   */
  isRecall?: number;

  /**
   * 发布日期
   */
  publishDate?: string;

  /**
   * 文档编号
   */
  documentNo?: string;

  /**
   * 公文内容
   */
  documentContent?: string;

  /**
   * 附件文件ID串
   */
  attachmentOssIds?: string;

  /**
   * 可阅读人员ID列表
   */
  readerUserIds?: Array<string | number>;

  /**
   * 备注
   */
  remark?: string;

}

export interface DocumentQuery extends PageQuery {

  /**
   * 公文标题
   */
  documentTitle?: string;

  /**
   * 公文类型字典项ID
   */
  documentTypeId?: string | number;

  /**
   * 公文来源字典项ID
   */
  documentSourceId?: string | number;

  /**
   * 发文部门ID
   */
  sendDeptId?: string | number;

  /**
   * 紧急程度字典项ID
   */
  urgencyLevelId?: string | number;

  /**
   * 密级字典项ID
   */
  secretLevelId?: string | number;

  /**
   * 是否回执 0:否 1:是
   */
  isRecall?: number;

  /**
   * 发布日期
   */
  publishDate?: string;

  /**
   * 文档编号
   */
  documentNo?: string;

  /**
   * 公文内容
   */
  documentContent?: string;

  /**
   * 日期范围参数
   */
  params?: any;
}
