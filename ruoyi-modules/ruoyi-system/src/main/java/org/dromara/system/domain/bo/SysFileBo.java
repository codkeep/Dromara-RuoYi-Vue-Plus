package org.dromara.system.domain.bo;

import org.dromara.system.domain.SysFile;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * 文件业务对象 sys_file
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = SysFile.class, reverseConvertGenerate = false)
public class SysFileBo extends BaseEntity {

    /**
     * 主键ID
     */
    @NotNull(message = "主键ID不能为空", groups = { EditGroup.class })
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


}
