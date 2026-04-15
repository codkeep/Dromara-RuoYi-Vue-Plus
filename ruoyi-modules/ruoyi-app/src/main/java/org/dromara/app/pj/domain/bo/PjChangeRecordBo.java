package org.dromara.app.pj.domain.bo;

import org.dromara.app.pj.domain.PjChangeRecord;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 项目变更记录业务对象 pj_change_record
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = PjChangeRecord.class, reverseConvertGenerate = false)
public class PjChangeRecordBo extends BaseEntity {

    /**
     * 主键ID
     */
    @NotNull(message = "主键ID不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 项目ID
     */
    private Long projectId;

    /**
     * 变更标题
     */
    @NotBlank(message = "变更标题不能为空", groups = { AddGroup.class, EditGroup.class })
    private String changeTitle;

    /**
     * 变更类型字典项ID
     */
    private Long changeTypeId;

    /**
     * 变更金额
     */
    private Long changeAmount;

    /**
     * 变更原因
     */
    private String changeReason;

    /**
     * 变更描述
     */
    private String changeDesc;

    /**
     * 备注
     */
    private String remark;


}
