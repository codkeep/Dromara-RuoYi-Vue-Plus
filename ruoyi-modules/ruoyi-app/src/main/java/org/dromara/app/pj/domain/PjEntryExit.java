package org.dromara.app.pj.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 进出场记录对象 pj_entry_exit
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("pj_entry_exit")
public class PjEntryExit extends TenantEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id")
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
