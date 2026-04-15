package org.dromara.app.pj.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.app.pj.domain.PjEntryExit;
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
 * 进出场记录视图对象 pj_entry_exit
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = PjEntryExit.class)
public class PjEntryExitVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @ExcelProperty(value = "主键ID")
    private Long id;

    /**
     * 项目ID
     */
    @ExcelProperty(value = "项目ID")
    private Long projectId;

    /**
     * 日期
     */
    @ExcelProperty(value = "日期")
    private Date recordDate;

    /**
     * 类型字典项ID
     */
    @ExcelProperty(value = "类型字典项ID")
    private Long recordTypeId;

    /**
     * 分类字典项ID
     */
    @ExcelProperty(value = "分类字典项ID")
    private Long categoryId;

    /**
     * 数量
     */
    @ExcelProperty(value = "数量")
    private Long quantity;

    /**
     * 名称/人员信息
     */
    @ExcelProperty(value = "名称/人员信息")
    private String targetName;

    /**
     * 负责人ID
     */
    @ExcelProperty(value = "负责人ID")
    private Long responsibleUserId;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    private String remark;


}
