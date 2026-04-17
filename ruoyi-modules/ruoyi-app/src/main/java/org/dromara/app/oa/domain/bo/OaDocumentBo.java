package org.dromara.app.oa.domain.bo;

import org.dromara.app.oa.domain.OaDocument;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.util.Date;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * 公文主业务对象 oa_document
 *
 * @author Lion Li
 * @date 2026-04-17
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = OaDocument.class, reverseConvertGenerate = false)
public class OaDocumentBo extends BaseEntity {

    /**
     * 主键ID
     */
    @NotNull(message = "主键ID不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 公文标题
     */
    @NotBlank(message = "公文标题不能为空", groups = { AddGroup.class, EditGroup.class })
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
    @NotNull(message = "是否回执 0:否 1:是不能为空", groups = { AddGroup.class, EditGroup.class })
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
     * 可阅读人员ID列表
     */
    private List<Long> readerUserIds;

    /**
     * 备注
     */
    private String remark;


}
