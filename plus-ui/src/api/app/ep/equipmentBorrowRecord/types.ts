export interface EquipmentBorrowRecordVO {
  /**
   * 主键ID
   */
  id: string | number;

  /**
   * 资产ID
   */
  assetId: string | number;

  /**
   * 借用人ID
   */
  borrowUserId: string | number;

  /**
   * 借用时间
   */
  borrowTime: string;

  /**
   * 借用事由
   */
  borrowReason: string;

  /**
   * 预计归还日期
   */
  expectedReturnDate: string;

  /**
   * 实际归还时间
   */
  actualReturnTime: string;

  /**
   * 归还人ID
   */
  returnUserId: string | number;

  /**
   * 归还状况 1:完好 2:轻微损坏 3:严重损坏
   */
  returnCondition: number;

  /**
   * 归还说明
   */
  returnDesc: string;

  /**
   * 借用状态 1:借用中 2:已归还
   */
  borrowStatus: number;

  /**
   * 资产当前状态快照
   */
  assetCurrentStatus: number;

  /**
   * 备注
   */
  remark: string;

}

export interface EquipmentBorrowRecordForm extends BaseEntity {
  /**
   * 主键ID
   */
  id?: string | number;

  /**
   * 资产ID
   */
  assetId?: string | number;

  /**
   * 借用人ID
   */
  borrowUserId?: string | number;

  /**
   * 借用时间
   */
  borrowTime?: string;

  /**
   * 借用事由
   */
  borrowReason?: string;

  /**
   * 预计归还日期
   */
  expectedReturnDate?: string;

  /**
   * 实际归还时间
   */
  actualReturnTime?: string;

  /**
   * 归还人ID
   */
  returnUserId?: string | number;

  /**
   * 归还状况 1:完好 2:轻微损坏 3:严重损坏
   */
  returnCondition?: number;

  /**
   * 归还说明
   */
  returnDesc?: string;

  /**
   * 借用状态 1:借用中 2:已归还
   */
  borrowStatus?: number;

  /**
   * 资产当前状态快照
   */
  assetCurrentStatus?: number;

  /**
   * 备注
   */
  remark?: string;

}

export interface EquipmentBorrowRecordQuery extends PageQuery {

  /**
   * 资产ID
   */
  assetId?: string | number;

  /**
   * 借用人ID
   */
  borrowUserId?: string | number;

  /**
   * 借用时间
   */
  borrowTime?: string;

  /**
   * 借用事由
   */
  borrowReason?: string;

  /**
   * 预计归还日期
   */
  expectedReturnDate?: string;

  /**
   * 实际归还时间
   */
  actualReturnTime?: string;

  /**
   * 归还人ID
   */
  returnUserId?: string | number;

  /**
   * 归还状况 1:完好 2:轻微损坏 3:严重损坏
   */
  returnCondition?: number;

  /**
   * 归还说明
   */
  returnDesc?: string;

  /**
   * 借用状态 1:借用中 2:已归还
   */
  borrowStatus?: number;

  /**
   * 资产当前状态快照
   */
  assetCurrentStatus?: number;

  /**
   * 日期范围参数
   */
  params?: any;
}
