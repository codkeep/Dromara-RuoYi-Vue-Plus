package org.dromara.app.tpl.domain.bo;

import org.dromara.app.tpl.domain.TplTemplate;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 模板业务对象 tpl_template
 *
 * @author Lion Li
 * @date 2026-04-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = TplTemplate.class, reverseConvertGenerate = false)
public class TplTemplateBo extends BaseEntity {

    /**
     * 主键ID
     */
    @NotNull(message = "主键ID不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 模板名称
     */
    @NotBlank(message = "模板名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String templateName;

    /**
     * 项目类型字典项ID
     */
    private Long projectTypeId;

    /**
     * 配置编码
     */
    private String configCode;

    /**
     * 模板描述
     */
    private String templateDesc;

    /**
     * 备注
     */
    private String remark;


}
