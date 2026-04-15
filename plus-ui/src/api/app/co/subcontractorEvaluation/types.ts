export interface SubcontractorEvaluationVO {
  /**
   * 主键ID
   */
  id: string | number;

  /**
   * 分包商名称
   */
  subcontractorName: string;

  /**
   * 合同ID
   */
  contractId: string | number;

  /**
   * 质量评分
   */
  qualityScore: number;

  /**
   * 安全评分
   */
  safetyScore: number;

  /**
   * 工期评分
   */
  scheduleScore: number;

  /**
   * 综合评分
   */
  totalScore: number;

  /**
   * 评价等级，如优、良、中、差
   */
  evaluationLevel: string;

  /**
   * 评价内容
   */
  evaluationContent: string;

  /**
   * 评价人ID
   */
  evaluatorUserId: string | number;

  /**
   * 评价时间
   */
  evaluationTime: string;

  /**
   * 备注
   */
  remark: string;

}

export interface SubcontractorEvaluationForm extends BaseEntity {
  /**
   * 主键ID
   */
  id?: string | number;

  /**
   * 分包商名称
   */
  subcontractorName?: string;

  /**
   * 合同ID
   */
  contractId?: string | number;

  /**
   * 质量评分
   */
  qualityScore?: number;

  /**
   * 安全评分
   */
  safetyScore?: number;

  /**
   * 工期评分
   */
  scheduleScore?: number;

  /**
   * 综合评分
   */
  totalScore?: number;

  /**
   * 评价等级，如优、良、中、差
   */
  evaluationLevel?: string;

  /**
   * 评价内容
   */
  evaluationContent?: string;

  /**
   * 评价人ID
   */
  evaluatorUserId?: string | number;

  /**
   * 评价时间
   */
  evaluationTime?: string;

  /**
   * 备注
   */
  remark?: string;

}

export interface SubcontractorEvaluationQuery extends PageQuery {

  /**
   * 分包商名称
   */
  subcontractorName?: string;

  /**
   * 合同ID
   */
  contractId?: string | number;

  /**
   * 质量评分
   */
  qualityScore?: number;

  /**
   * 安全评分
   */
  safetyScore?: number;

  /**
   * 工期评分
   */
  scheduleScore?: number;

  /**
   * 综合评分
   */
  totalScore?: number;

  /**
   * 评价等级，如优、良、中、差
   */
  evaluationLevel?: string;

  /**
   * 评价内容
   */
  evaluationContent?: string;

  /**
   * 评价人ID
   */
  evaluatorUserId?: string | number;

  /**
   * 评价时间
   */
  evaluationTime?: string;

  /**
   * 日期范围参数
   */
  params?: any;
}
