package org.dromara.app.oa.domain.bo;

import org.dromara.app.oa.domain.OaDocumentReader;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 公文可阅读人员业务对象 oa_document_reader
 *
 * @author Lion Li
 * @date 2026-04-17
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = OaDocumentReader.class, reverseConvertGenerate = false)
public class OaDocumentReaderBo extends BaseEntity {

    /**
     * 主键ID
     */
    @NotNull(message = "主键ID不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 公文ID
     */
    @NotNull(message = "公文ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long documentId;

    /**
     * 可阅读人员ID
     */
    @NotNull(message = "可阅读人员ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long userId;

    /**
     * 是否已读
     */
    private Long status;

    /**
     * 备注
     */
    private String remark;


}
