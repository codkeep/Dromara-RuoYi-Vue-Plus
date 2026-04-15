export interface FolderVO {
  /**
   * 主键ID
   */
  id: string | number;

  /**
   * 父id
   */
  pid: string | number;

  /**
   * 模板ID
   */
  templateId: string | number;

  /**
   * 文件夹名称
   */
  folderName: string;

  /**
   * 文件夹描述
   */
  folderDesc: string;

  /**
   * 最大文件大小(MB)
   */
  maxFileSizeMb: number;

  /**
   * 排序
   */
  sortNo: number;

  /**
   * 备注
   */
  remark: string;

}

export interface FolderForm extends BaseEntity {
  /**
   * 主键ID
   */
  id?: string | number;

  /**
   * 父id
   */
  pid?: string | number;

  /**
   * 模板ID
   */
  templateId?: string | number;

  /**
   * 文件夹名称
   */
  folderName?: string;

  /**
   * 文件夹描述
   */
  folderDesc?: string;

  /**
   * 最大文件大小(MB)
   */
  maxFileSizeMb?: number;

  /**
   * 排序
   */
  sortNo?: number;

  /**
   * 备注
   */
  remark?: string;

}

export interface FolderQuery extends PageQuery {

  /**
   * 父id
   */
  pid?: string | number;

  /**
   * 模板ID
   */
  templateId?: string | number;

  /**
   * 文件夹名称
   */
  folderName?: string;

  /**
   * 文件夹描述
   */
  folderDesc?: string;

  /**
   * 最大文件大小(MB)
   */
  maxFileSizeMb?: number;

  /**
   * 排序
   */
  sortNo?: number;

  /**
   * 日期范围参数
   */
  params?: any;
}
