package org.dromara.app.pj.domain.bo;

import org.dromara.app.pj.domain.PjProjectCertificate;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 用户角色定义业务对象 pj_project_certificate
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = PjProjectCertificate.class, reverseConvertGenerate = false)
public class PjProjectCertificateBo extends BaseEntity {

    /**
     * 用户角色ID
     */
    @NotNull(message = "用户角色ID不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 项目id
     */
    @NotNull(message = "项目id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long projectId;

    /**
     * 证书id
     */
    @NotNull(message = "证书id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long certificateId;


}
