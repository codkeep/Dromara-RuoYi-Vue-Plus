package org.dromara.system.domain.vo;

import org.dromara.system.domain.SysCodeRule;
import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;



/**
 * 编码规则主视图对象 sys_code_rule
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = SysCodeRule.class)
public class SysCodeRuleVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @ExcelProperty(value = "主键ID")
    private Long id;

    /**
     * 规则名称
     */
    @ExcelProperty(value = "规则名称")
    private String ruleName;

    /**
     * 规则编码
     */
    @ExcelProperty(value = "规则编码")
    private String ruleCode;

    /**
     * 适用业务类型
     */
    @ExcelProperty(value = "适用业务类型")
    private String bizType;

    /**
     * 规则描述
     */
    @ExcelProperty(value = "规则描述")
    private String ruleDesc;

    /**
     * 分隔符
     */
    @ExcelProperty(value = "分隔符")
    private String separatorSymbol;

    /**
     * 编码段配置JSON
     */
    @ExcelProperty(value = "编码段配置JSON")
    private String segmentConfigJson;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    private String remark;


}
