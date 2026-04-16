export interface FileVO {
  /**
   * 主键ID
   */
  id: string | number;

  /**
   * 父id
   */
  pid: string | number;

  /**
   * 文档类型字典项ID
   */
  documentTypeId: string | number;

  /**
   * 文档编号
   */
  documentNo: string;

  /**
   * 文档版本
   */
  documentVersion: string;

  /**
   * 发布日期
   */
  publishDate: string;

  /**
   * 更新原因
   */
  updateReason: string;

  /**
   * 文件名
   */
  fileName: string;

  /**
   * 原始文件名
   */
  originalFileName: string;

  /**
   * 文件存储地址
   */
  fileUrl: string;

  /**
   * 文件后缀
   */
  fileSuffix: string;

  /**
   * 文件大小，单位字节
   */
  fileSize: number;

  /**
   * 文件MD5
   */
  fileMd5: string;

  /**
   * 存储类型：local、minio、oss等
   */
  storageType: string;

  /**
   * 业务类型
   */
  businessType: string;

  /**
   * 业务id
   */
  businessId: string | number;

  /**
   * 位置
   */
  position?: number;

  /**
   * 备注
   */
  remark: string;

}

export interface FileUploadVO {
  fileId: string;
  fileName: string;
  url: string;
}

export interface FileForm extends BaseEntity {
  /**
   * 主键ID
   */
  id?: string | number;

  /**
   * 父id
   */
  pid?: string | number;

  /**
   * 文档类型字典项ID
   */
  documentTypeId?: string | number;

  /**
   * 文档编号
   */
  documentNo?: string;

  /**
   * 文档版本
   */
  documentVersion?: string;

  /**
   * 发布日期
   */
  publishDate?: string;

  /**
   * 更新原因
   */
  updateReason?: string;

  /**
   * 文件名
   */
  fileName?: string;

  /**
   * 原始文件名
   */
  originalFileName?: string;

  /**
   * 文件存储地址
   */
  fileUrl?: string;

  /**
   * 文件后缀
   */
  fileSuffix?: string;

  /**
   * 文件大小，单位字节
   */
  fileSize?: number;

  /**
   * 文件MD5
   */
  fileMd5?: string;

  /**
   * 存储类型：local、minio、oss等
   */
  storageType?: string;

  /**
   * 业务类型
   */
  businessType?: string;

  /**
   * 业务id
   */
  businessId?: string | number;

  /**
   * 位置
   */
  position?: number;

  /**
   * 备注
   */
  remark?: string;

}

export interface FileQuery extends PageQuery {

  /**
   * 父id
   */
  pid?: string | number;

  /**
   * 文档类型字典项ID
   */
  documentTypeId?: string | number;

  /**
   * 文档编号
   */
  documentNo?: string;

  /**
   * 文档版本
   */
  documentVersion?: string;

  /**
   * 发布日期
   */
  publishDate?: string;

  /**
   * 更新原因
   */
  updateReason?: string;

  /**
   * 文件名
   */
  fileName?: string;

  /**
   * 原始文件名
   */
  originalFileName?: string;

  /**
   * 文件存储地址
   */
  fileUrl?: string;

  /**
   * 文件后缀
   */
  fileSuffix?: string;

  /**
   * 文件大小，单位字节
   */
  fileSize?: number;

  /**
   * 文件MD5
   */
  fileMd5?: string;

  /**
   * 存储类型：local、minio、oss等
   */
  storageType?: string;

  /**
   * 业务类型
   */
  businessType?: string;

  /**
   * 业务id
   */
  businessId?: string | number;

  /**
   * 位置
   */
  position?: number;

  /**
   * 日期范围参数
   */
  params?: any;
}
