export interface TaskVO {
  /**
   * 主键ID
   */
  id: string | number;

  /**
   * 文件夹ID
   */
  folderId: string | number;

  /**
   * 任务名称
   */
  taskName: string;

  /**
   * 任务描述
   */
  taskDesc: string;

  /**
   * 任务类型
   */
  taskType: string;

  /**
   * 循环周期字典项ID
   */
  cycleFrequencyId: string | number;

  /**
   * 任务优先级字典项ID
   */
  taskPriorityId: string | number;

  /**
   * 排序
   */
  sortNo: number;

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
   * 文件夹ID
   */
  folderId?: string | number;

  /**
   * 任务名称
   */
  taskName?: string;

  /**
   * 任务描述
   */
  taskDesc?: string;

  /**
   * 任务类型
   */
  taskType?: string;

  /**
   * 循环周期字典项ID
   */
  cycleFrequencyId?: string | number;

  /**
   * 任务优先级字典项ID
   */
  taskPriorityId?: string | number;

  /**
   * 排序
   */
  sortNo?: number;

  /**
   * 备注
   */
  remark?: string;

}

export interface TaskQuery extends PageQuery {

  /**
   * 文件夹ID
   */
  folderId?: string | number;

  /**
   * 任务名称
   */
  taskName?: string;

  /**
   * 任务描述
   */
  taskDesc?: string;

  /**
   * 任务类型
   */
  taskType?: string;

  /**
   * 循环周期字典项ID
   */
  cycleFrequencyId?: string | number;

  /**
   * 任务优先级字典项ID
   */
  taskPriorityId?: string | number;

  /**
   * 排序
   */
  sortNo?: number;

  /**
   * 日期范围参数
   */
  params?: any;
}
