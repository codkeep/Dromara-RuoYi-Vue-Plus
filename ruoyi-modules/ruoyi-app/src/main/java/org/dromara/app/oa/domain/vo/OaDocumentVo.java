package org.dromara.app.oa.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.app.oa.domain.OaDocument;
import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;
import java.util.List;



/**
 * 公文主视图对象 oa_document
 *
 * @author Lion Li
 * @date 2026-04-17
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = OaDocument.class)
public class OaDocumentVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @ExcelProperty(value = "主键ID")
    private Long id;

    /**
     * 公文标题
     */
    @ExcelProperty(value = "公文标题")
    private String documentTitle;

    /**
     * 公文类型字典项ID
     */
    @ExcelProperty(value = "公文类型字典项ID")
    private Long documentTypeId;

    /**
     * 公文来源字典项ID
     */
    @ExcelProperty(value = "公文来源字典项ID")
    private Long documentSourceId;

    /**
     * 发文部门ID
     */
    @ExcelProperty(value = "发文部门ID")
    private Long sendDeptId;

    /**
     * 紧急程度字典项ID
     */
    @ExcelProperty(value = "紧急程度字典项ID")
    private Long urgencyLevelId;

    /**
     * 密级字典项ID
     */
    @ExcelProperty(value = "密级字典项ID")
    private Long secretLevelId;

    /**
     * 是否回执 0:否 1:是
     */
    @ExcelProperty(value = "是否回执 0:否 1:是")
    private Long isRecall;

    /**
     * 发布日期
     */
    @ExcelProperty(value = "发布日期")
    private Date publishDate;

    /**
     * 文档编号
     */
    @ExcelProperty(value = "文档编号")
    private String documentNo;

    /**
     * 公文内容
     */
    @ExcelProperty(value = "公文内容")
    private String documentContent;

    /**
     * 附件文件ID串
     */
    @ExcelProperty(value = "附件文件ID串")
    private String attachmentOssIds;

    /**
     * 可阅读人员ID列表
     */
    private List<Long> readerUserIds;

    /**
     * 可阅读人员名称
     */
    private String readerUserNames;

    /**
     * 拟稿人
     */
    private String drafterName;

    /**
     * 发文部门名称
     */
    private String sendDeptName;

    /**
     * 回执状态
     */
    private Long recallStatus;

    /**
     * 回执状态名称
     */
    private String recallStatusName;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 创建人
     */
    private Long createBy;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    private String remark;


}
