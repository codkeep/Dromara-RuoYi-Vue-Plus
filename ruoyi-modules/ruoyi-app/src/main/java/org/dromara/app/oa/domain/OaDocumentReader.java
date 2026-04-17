package org.dromara.app.oa.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 公文可阅读人员对象 oa_document_reader
 *
 * @author Lion Li
 * @date 2026-04-17
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("oa_document_reader")
public class OaDocumentReader extends TenantEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 公文ID
     */
    private Long documentId;

    /**
     * 可阅读人员ID
     */
    private Long userId;

    /**
     * 是否已读
     */
    private Long status;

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
