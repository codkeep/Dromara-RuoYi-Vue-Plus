export interface TaskVO {
  /**
   * 主键ID
   */
  id: string | number;

  /**
   * 项目id
   */
  projectId: string | number;

  /**
   * 任务名称
   */
  taskName: string;

  /**
   * 任务类别
   */
  taskType: number;

  /**
   * 执行频次字典项ID
   */
  executeFrequencyId: string | number;

  /**
   * 任务状态 1:待执行 2:执行中 3:已完成 4:已关闭
   */
  taskStatus: number;

  /**
   * 任务描述
   */
  taskDesc: string;

  /**
   * 上次执行时间
   */
  lastExecuteTime: string;

  /**
   * 备注
   */
  remark: string;

}

export interface TaskForm extends BaseEntity {
  /**
   * 主键ID
   */
  id?: string | number;

  /**
   * 项目id
   */
  projectId?: string | number;

  /**
   * 任务名称
   */
  taskName?: string;

  /**
   * 任务类别
   */
  taskType?: number;

  /**
   * 执行频次字典项ID
   */
  executeFrequencyId?: string | number;

  /**
   * 任务状态 1:待执行 2:执行中 3:已完成 4:已关闭
   */
  taskStatus?: number;

  /**
   * 任务描述
   */
  taskDesc?: string;

  /**
   * 上次执行时间
   */
  lastExecuteTime?: string;

  /**
   * 备注
   */
  remark?: string;

}

export interface TaskQuery extends PageQuery {

  /**
   * 项目id
   */
  projectId?: string | number;

  /**
   * 任务名称
   */
  taskName?: string;

  /**
   * 任务类别
   */
  taskType?: number;

  /**
   * 执行频次字典项ID
   */
  executeFrequencyId?: string | number;

  /**
   * 任务状态 1:待执行 2:执行中 3:已完成 4:已关闭
   */
  taskStatus?: number;

  /**
   * 任务描述
   */
  taskDesc?: string;

  /**
   * 上次执行时间
   */
  lastExecuteTime?: string;

  /**
   * 日期范围参数
   */
  params?: any;
}
