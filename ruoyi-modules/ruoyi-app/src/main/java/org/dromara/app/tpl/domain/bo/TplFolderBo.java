package org.dromara.app.tpl.domain.bo;

import org.dromara.app.tpl.domain.TplFolder;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 模板文件夹业务对象 tpl_folder
 *
 * @author Lion Li
 * @date 2026-04-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = TplFolder.class, reverseConvertGenerate = false)
public class TplFolderBo extends BaseEntity {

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
     * 模板ID
     */
    @NotNull(message = "模板ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long templateId;

    /**
     * 文件夹名称
     */
    @NotBlank(message = "文件夹名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String folderName;

    /**
     * 文件夹描述
     */
    private String folderDesc;

    /**
     * 最大文件大小(MB)
     */
    private Long maxFileSizeMb;

    /**
     * 排序
     */
    private Long sortNo;

    /**
     * 备注
     */
    private String remark;


}
