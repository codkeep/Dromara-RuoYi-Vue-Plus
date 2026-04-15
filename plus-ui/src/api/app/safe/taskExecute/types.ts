export interface TaskExecuteVO {
  /**
   * 主键ID
   */
  id: string | number;

  /**
   * 安全任务ID
   */
  taskId: string | number;

  /**
   * 执行人员ID
   */
  executorUserId: string | number;

  /**
   * 执行时间
   */
  executeTime: string;

  /**
   * 执行内容
   */
  executeContent: string;

  /**
   * 记录状态 1:已执行 2:已提交 3:已作废
   */
  recordStatus: number;

  /**
   * 备注
   */
  remark: string;

}

export interface TaskExecuteForm extends BaseEntity {
  /**
   * 主键ID
   */
  id?: string | number;

  /**
   * 安全任务ID
   */
  taskId?: string | number;

  /**
   * 执行人员ID
   */
  executorUserId?: string | number;

  /**
   * 执行时间
   */
  executeTime?: string;

  /**
   * 执行内容
   */
  executeContent?: string;

  /**
   * 记录状态 1:已执行 2:已提交 3:已作废
   */
  recordStatus?: number;

  /**
   * 备注
   */
  remark?: string;

}

export interface TaskExecuteQuery extends PageQuery {

  /**
   * 安全任务ID
   */
  taskId?: string | number;

  /**
   * 执行人员ID
   */
  executorUserId?: string | number;

  /**
   * 执行时间
   */
  executeTime?: string;

  /**
   * 执行内容
   */
  executeContent?: string;

  /**
   * 记录状态 1:已执行 2:已提交 3:已作废
   */
  recordStatus?: number;

  /**
   * 日期范围参数
   */
  params?: any;
}
