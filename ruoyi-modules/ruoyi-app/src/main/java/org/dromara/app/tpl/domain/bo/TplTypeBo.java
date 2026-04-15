package org.dromara.app.tpl.domain.bo;

import org.dromara.app.tpl.domain.TplType;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 模板类型业务对象 tpl_type
 *
 * @author Lion Li
 * @date 2026-04-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = TplType.class, reverseConvertGenerate = false)
public class TplTypeBo extends BaseEntity {

    /**
     * 主键ID
     */
    @NotNull(message = "主键ID不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 类型名称
     */
    @NotBlank(message = "类型名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String typeName;

    /**
     * 配置编码
     */
    private String configCode;

    /**
     * 状态
     */
    private Long status;

    /**
     * 备注
     */
    private String remark;


}
