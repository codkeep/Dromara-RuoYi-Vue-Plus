package org.dromara.system.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.SysFileZip;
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
 * 打包历史视图对象 sys_file_zip
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = SysFileZip.class)
public class SysFileZipVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @ExcelProperty(value = "主键ID")
    private Long id;

    /**
     * 开始时间
     */
    @ExcelProperty(value = "开始时间")
    private Date startDate;

    /**
     * 结束时间
     */
    @ExcelProperty(value = "结束时间")
    private Date endDate;

    /**
     * 打包状态
     */
    @ExcelProperty(value = "打包状态")
    private Long status;

    /**
     * 文件大小，单位字节
     */
    @ExcelProperty(value = "文件大小，单位字节")
    private Long fileSize;

    /**
     * 文件存储地址
     */
    @ExcelProperty(value = "文件存储地址")
    private String fileUrl;

    /**
     * 文件MD5
     */
    @ExcelProperty(value = "文件MD5")
    private String fileMd5;

    /**
     * 打包列表分类
     */
    @ExcelProperty(value = "打包列表分类")
    private String type;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    private String remark;


}
