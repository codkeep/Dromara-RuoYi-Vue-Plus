package org.dromara.app.tpl.domain.vo;

import org.dromara.app.tpl.domain.TplPost;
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
 * 模板岗位视图对象 tpl_post
 *
 * @author Lion Li
 * @date 2026-04-14
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = TplPost.class)
public class TplPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @ExcelProperty(value = "主键ID")
    private Long id;

    /**
     * 模板ID
     */
    @ExcelProperty(value = "模板ID")
    private Long templateId;

    /**
     * 岗位名称
     */
    @ExcelProperty(value = "岗位名称")
    private String postName;

    /**
     * 岗位描述
     */
    @ExcelProperty(value = "岗位描述")
    private String postDesc;

    /**
     * 排序
     */
    @ExcelProperty(value = "排序")
    private Long sortNo;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    private String remark;


}
