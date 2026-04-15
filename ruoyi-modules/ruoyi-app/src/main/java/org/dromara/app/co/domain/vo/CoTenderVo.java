package org.dromara.app.co.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.app.co.domain.CoTender;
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
 * 招标主视图对象 co_tender
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = CoTender.class)
public class CoTenderVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @ExcelProperty(value = "主键ID")
    private Long id;

    /**
     * 项目名称
     */
    @ExcelProperty(value = "项目名称")
    private String projectName;

    /**
     * 招标方式字典项ID
     */
    @ExcelProperty(value = "招标方式字典项ID")
    private Long tenderMethodId;

    /**
     * 附件数量
     */
    @ExcelProperty(value = "附件数量")
    private Long attachmentCount;

    /**
     * 开标时间
     */
    @ExcelProperty(value = "开标时间")
    private Date bidOpenTime;

    /**
     * 投标开始时间
     */
    @ExcelProperty(value = "投标开始时间")
    private Date bidStartTime;

    /**
     * 投标结束时间
     */
    @ExcelProperty(value = "投标结束时间")
    private Date bidEndTime;

    /**
     * 招标要求
     */
    @ExcelProperty(value = "招标要求")
    private String tenderRequirement;

    /**
     * 中标供应商ID
     */
    @ExcelProperty(value = "中标供应商ID")
    private Long winningSupplierId;

    /**
     * 中标价格（元）
     */
    @ExcelProperty(value = "中标价格", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "元=")
    private Long winningPrice;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    private String remark;


}
