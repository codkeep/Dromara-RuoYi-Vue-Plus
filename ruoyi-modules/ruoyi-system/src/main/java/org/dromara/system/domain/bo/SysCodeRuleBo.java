package org.dromara.system.domain.bo;

import org.dromara.system.domain.SysCodeRule;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 编码规则主业务对象 sys_code_rule
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = SysCodeRule.class, reverseConvertGenerate = false)
public class SysCodeRuleBo extends BaseEntity {

    /**
     * 主键ID
     */
    @NotNull(message = "主键ID不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 规则名称
     */
    @NotBlank(message = "规则名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String ruleName;

    /**
     * 规则编码
     */
    private String ruleCode;

    /**
     * 适用业务类型
     */
    private String bizType;

    /**
     * 规则描述
     */
    private String ruleDesc;

    /**
     * 分隔符
     */
    private String separatorSymbol;

    /**
     * 编码段配置JSON
     */
    private String segmentConfigJson;

    /**
     * 备注
     */
    private String remark;


}
