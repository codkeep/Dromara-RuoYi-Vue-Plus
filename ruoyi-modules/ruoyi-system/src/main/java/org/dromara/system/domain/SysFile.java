package org.dromara.system.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 文件对象 sys_file
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("sys_file")
public class SysFile extends TenantEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 父id
     */
    private Long pid;

    /**
     * 文档类型字典项ID
     */
    private Long documentTypeId;

    /**
     * 文档编号
     */
    private String documentNo;

    /**
     * 文档版本
     */
    private String documentVersion;

    /**
     * 发布日期
     */
    private Date publishDate;

    /**
     * 更新原因
     */
    private String updateReason;

    /**
     * 文件名
     */
    private String fileName;

    /**
     * 原始文件名
     */
    private String originalFileName;

    /**
     * 文件存储地址
     */
    private String fileUrl;

    /**
     * 文件后缀
     */
    private String fileSuffix;

    /**
     * 文件大小，单位字节
     */
    private Long fileSize;

    /**
     * 文件MD5
     */
    private String fileMd5;

    /**
     * 存储类型：local、minio、oss等
     */
    private String storageType;

    /**
     * 业务类型
     */
    private String businessType;

    /**
     * 业务id
     */
    private Long businessId;

    /**
     * 位置
     */
    private Integer position;

    /**
     * 备注
     */
    private String remark;

    /**
     * 版本号
     */
    @Version
    private Long version;

    /**
     * 删除标志（0代表存在 1代表删除）
     */
    @TableLogic
    private String delFlag;


}
