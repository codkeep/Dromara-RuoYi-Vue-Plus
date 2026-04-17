package org.dromara.app.oa.domain.vo;

import org.dromara.app.oa.domain.OaDocumentReader;
import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;



/**
 * 公文可阅读人员视图对象 oa_document_reader
 *
 * @author Lion Li
 * @date 2026-04-17
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = OaDocumentReader.class)
public class OaDocumentReaderVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @ExcelProperty(value = "主键ID")
    private Long id;

    /**
     * 公文ID
     */
    @ExcelProperty(value = "公文ID")
    private Long documentId;

    /**
     * 可阅读人员ID
     */
    @ExcelProperty(value = "可阅读人员ID")
    private Long userId;

    /**
     * 是否已读
     */
    @ExcelProperty(value = "是否已读")
    private Long status;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    private String remark;


}
