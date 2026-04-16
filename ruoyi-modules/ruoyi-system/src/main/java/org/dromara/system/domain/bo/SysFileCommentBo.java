package org.dromara.system.domain.bo;

import org.dromara.system.domain.SysFileComment;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 文件评论业务对象 sys_file_comment
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = SysFileComment.class, reverseConvertGenerate = false)
public class SysFileCommentBo extends BaseEntity {

    /**
     * 主键ID
     */
    @NotNull(message = "主键ID不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 父id
     */
    private Long pid;

    /**
     * 文件id
     */
    private Long fileId;

    /**
     * 评论
     */
    private String comment;

    /**
     * 备注
     */
    private String remark;


}
