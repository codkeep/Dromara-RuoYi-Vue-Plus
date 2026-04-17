package org.dromara.app.oa.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 公文主对象 oa_document
 *
 * @author Lion Li
 * @date 2026-04-17
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("oa_document")
public class OaDocument extends TenantEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 公文标题
     */
    private String documentTitle;

    /**
     * 公文类型字典项ID
     */
    private Long documentTypeId;

    /**
     * 公文来源字典项ID
     */
    private Long documentSourceId;

    /**
     * 发文部门ID
     */
    private Long sendDeptId;

    /**
     * 紧急程度字典项ID
     */
    private Long urgencyLevelId;

    /**
     * 密级字典项ID
     */
    private Long secretLevelId;

    /**
     * 是否回执 0:否 1:是
     */
    private Long isRecall;

    /**
     * 发布日期
     */
    private Date publishDate;

    /**
     * 文档编号
     */
    private String documentNo;

    /**
     * 公文内容
     */
    private String documentContent;

    /**
     * 附件文件ID串
     */
    private String attachmentOssIds;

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
