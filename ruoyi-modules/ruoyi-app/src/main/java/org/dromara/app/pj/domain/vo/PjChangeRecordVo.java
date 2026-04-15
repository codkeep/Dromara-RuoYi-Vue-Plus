package org.dromara.app.pj.domain.vo;

import org.dromara.app.pj.domain.PjChangeRecord;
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
 * 项目变更记录视图对象 pj_change_record
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = PjChangeRecord.class)
public class PjChangeRecordVo implements Serializable {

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
     * 变更标题
     */
    @ExcelProperty(value = "变更标题")
    private String changeTitle;

    /**
     * 变更类型字典项ID
     */
    @ExcelProperty(value = "变更类型字典项ID")
    private Long changeTypeId;

    /**
     * 变更金额
     */
    @ExcelProperty(value = "变更金额")
    private Long changeAmount;

    /**
     * 变更原因
     */
    @ExcelProperty(value = "变更原因")
    private String changeReason;

    /**
     * 变更描述
     */
    @ExcelProperty(value = "变更描述")
    private String changeDesc;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    private String remark;


}
