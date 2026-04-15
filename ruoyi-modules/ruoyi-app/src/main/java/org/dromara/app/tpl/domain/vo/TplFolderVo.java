package org.dromara.app.tpl.domain.vo;

import org.dromara.app.tpl.domain.TplFolder;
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
 * 模板文件夹视图对象 tpl_folder
 *
 * @author Lion Li
 * @date 2026-04-14
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = TplFolder.class)
public class TplFolderVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @ExcelProperty(value = "主键ID")
    private Long id;

    /**
     * 父id
     */
    @ExcelProperty(value = "父id")
    private Long pid;

    /**
     * 模板ID
     */
    @ExcelProperty(value = "模板ID")
    private Long templateId;

    /**
     * 文件夹名称
     */
    @ExcelProperty(value = "文件夹名称")
    private String folderName;

    /**
     * 文件夹描述
     */
    @ExcelProperty(value = "文件夹描述")
    private String folderDesc;

    /**
     * 最大文件大小(MB)
     */
    @ExcelProperty(value = "最大文件大小(MB)")
    private Long maxFileSizeMb;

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
