package org.dromara.app.tpl.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 模板文件夹对象 tpl_folder
 *
 * @author Lion Li
 * @date 2026-04-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("tpl_folder")
public class TplFolder extends TenantEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 父id
     */
    private Long pid;

    /**
     * 模板ID
     */
    private Long templateId;

    /**
     * 文件夹名称
     */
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

    /**
     * 版本号
     */
    @Version
    private Long version;

    /**
     * 删除标志（0代表存在 1代表删除）
     */
    @TableLogic
    private String delFlag;


}
