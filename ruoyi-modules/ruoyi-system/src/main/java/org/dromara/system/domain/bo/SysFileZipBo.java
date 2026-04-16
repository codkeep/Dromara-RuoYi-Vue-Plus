package org.dromara.system.domain.bo;

import org.dromara.system.domain.SysFileZip;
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
 * 打包历史业务对象 sys_file_zip
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = SysFileZip.class, reverseConvertGenerate = false)
public class SysFileZipBo extends BaseEntity {

    /**
     * 主键ID
     */
    @NotNull(message = "主键ID不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 开始时间
     */
    private Date startDate;

    /**
     * 结束时间
     */
    private Date endDate;

    /**
     * 打包状态
     */
    private Long status;

    /**
     * 文件大小，单位字节
     */
    private Long fileSize;

    /**
     * 文件存储地址
     */
    private String fileUrl;

    /**
     * 文件MD5
     */
    private String fileMd5;

    /**
     * 打包列表分类
     */
    private String type;

    /**
     * 备注
     */
    private String remark;


}
