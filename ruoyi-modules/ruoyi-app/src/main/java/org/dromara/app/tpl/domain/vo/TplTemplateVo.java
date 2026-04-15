package org.dromara.app.tpl.domain.vo;

import org.dromara.app.tpl.domain.TplTemplate;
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
 * 模板视图对象 tpl_template
 *
 * @author Lion Li
 * @date 2026-04-14
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = TplTemplate.class)
public class TplTemplateVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @ExcelProperty(value = "主键ID")
    private Long id;

    /**
     * 模板名称
     */
    @ExcelProperty(value = "模板名称")
    private String templateName;

    /**
     * 项目类型字典项ID
     */
    @ExcelProperty(value = "项目类型字典项ID")
    private Long projectTypeId;

    /**
     * 配置编码
     */
    @ExcelProperty(value = "配置编码")
    private String configCode;

    /**
     * 模板描述
     */
    @ExcelProperty(value = "模板描述")
    private String templateDesc;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    private String remark;


}
