package org.dromara.app.pj.domain.bo;

import org.dromara.app.pj.domain.PjEntryExit;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * 进出场记录业务对象 pj_entry_exit
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = PjEntryExit.class, reverseConvertGenerate = false)
public class PjEntryExitBo extends BaseEntity {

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
     * 日期
     */
    private Date recordDate;

    /**
     * 类型字典项ID
     */
    private Long recordTypeId;

    /**
     * 分类字典项ID
     */
    private Long categoryId;

    /**
     * 数量
     */
    private Long quantity;

    /**
     * 名称/人员信息
     */
    private String targetName;

    /**
     * 负责人ID
     */
    private Long responsibleUserId;

    /**
     * 备注
     */
    private String remark;


}
