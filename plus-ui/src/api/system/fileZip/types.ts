export interface FileZipVO {
  /**
   * 主键ID
   */
  id: string | number;

  /**
   * 开始时间
   */
  startDate: string;

  /**
   * 结束时间
   */
  endDate: string;

  /**
   * 打包状态
   */
  status: number;

  /**
   * 文件大小，单位字节
   */
  fileSize: number;

  /**
   * 文件存储地址
   */
  fileUrl: string;

  /**
   * 文件MD5
   */
  fileMd5: string;

  /**
   * 打包列表分类
   */
  class: string;

  /**
   * 备注
   */
  remark: string;

}

export interface FileZipForm extends BaseEntity {
  /**
   * 主键ID
   */
  id?: string | number;

  /**
   * 开始时间
   */
  startDate?: string;

  /**
   * 结束时间
   */
  endDate?: string;

  /**
   * 打包状态
   */
  status?: number;

  /**
   * 文件大小，单位字节
   */
  fileSize?: number;

  /**
   * 文件存储地址
   */
  fileUrl?: string;

  /**
   * 文件MD5
   */
  fileMd5?: string;

  /**
   * 打包列表分类
   */
  class?: string;

  /**
   * 备注
   */
  remark?: string;

}

export interface FileZipQuery extends PageQuery {

  /**
   * 开始时间
   */
  startDate?: string;

  /**
   * 结束时间
   */
  endDate?: string;

  /**
   * 打包状态
   */
  status?: number;

  /**
   * 文件大小，单位字节
   */
  fileSize?: number;

  /**
   * 文件存储地址
   */
  fileUrl?: string;

  /**
   * 文件MD5
   */
  fileMd5?: string;

  /**
   * 打包列表分类
   */
  class?: string;

  /**
   * 日期范围参数
   */
  params?: any;
}
