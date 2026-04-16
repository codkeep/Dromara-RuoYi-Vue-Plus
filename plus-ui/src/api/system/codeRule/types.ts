export interface CodeRuleVO {
  /**
   * 主键ID
   */
  id: string | number;

  /**
   * 规则名称
   */
  ruleName: string;

  /**
   * 规则编码
   */
  ruleCode: string;

  /**
   * 适用业务类型
   */
  bizType: string;

  /**
   * 规则描述
   */
  ruleDesc: string;

  /**
   * 分隔符
   */
  separatorSymbol: string;

  /**
   * 编码段配置JSON
   */
  segmentConfigJson: string;

  /**
   * 备注
   */
  remark: string;

}

export interface CodeRuleForm extends BaseEntity {
  /**
   * 主键ID
   */
  id?: string | number;

  /**
   * 规则名称
   */
  ruleName?: string;

  /**
   * 规则编码
   */
  ruleCode?: string;

  /**
   * 适用业务类型
   */
  bizType?: string;

  /**
   * 规则描述
   */
  ruleDesc?: string;

  /**
   * 分隔符
   */
  separatorSymbol?: string;

  /**
   * 编码段配置JSON
   */
  segmentConfigJson?: string;

  /**
   * 备注
   */
  remark?: string;

}

export interface CodeRuleQuery extends PageQuery {

  /**
   * 规则名称
   */
  ruleName?: string;

  /**
   * 规则编码
   */
  ruleCode?: string;

  /**
   * 适用业务类型
   */
  bizType?: string;

  /**
   * 规则描述
   */
  ruleDesc?: string;

  /**
   * 分隔符
   */
  separatorSymbol?: string;

  /**
   * 编码段配置JSON
   */
  segmentConfigJson?: string;

  /**
   * 日期范围参数
   */
  params?: any;
}
