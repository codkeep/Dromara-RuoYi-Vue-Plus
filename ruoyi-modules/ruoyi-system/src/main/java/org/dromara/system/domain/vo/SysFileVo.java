package org.dromara.system.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.SysFile;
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
 * 文件视图对象 sys_file
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = SysFile.class)
public class SysFileVo implements Serializable {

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
     * 文档类型字典项ID
     */
    @ExcelProperty(value = "文档类型字典项ID")
    private Long documentTypeId;

    /**
     * 文档编号
     */
    @ExcelProperty(value = "文档编号")
    private String documentNo;

    /**
     * 文档版本
     */
    @ExcelProperty(value = "文档版本")
    private String documentVersion;

    /**
     * 发布日期
     */
    @ExcelProperty(value = "发布日期")
    private Date publishDate;

    /**
     * 更新原因
     */
    @ExcelProperty(value = "更新原因")
    private String updateReason;

    /**
     * 文件名
     */
    @ExcelProperty(value = "文件名")
    private String fileName;

    /**
     * 原始文件名
     */
    @ExcelProperty(value = "原始文件名")
    private String originalFileName;

    /**
     * 文件存储地址
     */
    @ExcelProperty(value = "文件存储地址")
    private String fileUrl;

    /**
     * 文件后缀
     */
    @ExcelProperty(value = "文件后缀")
    private String fileSuffix;

    /**
     * 文件大小，单位字节
     */
    @ExcelProperty(value = "文件大小，单位字节")
    private Long fileSize;

    /**
     * 文件MD5
     */
    @ExcelProperty(value = "文件MD5")
    private String fileMd5;

    /**
     * 存储类型：local、minio、oss等
     */
    @ExcelProperty(value = "存储类型：local、minio、oss等")
    private String storageType;

    /**
     * 业务类型
     */
    @ExcelProperty(value = "业务类型")
    private String businessType;

    /**
     * 业务id
     */
    @ExcelProperty(value = "业务id")
    private Long businessId;

    /**
     * 位置
     */
    @ExcelProperty(value = "位置")
    private Integer position;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    private String remark;


}
