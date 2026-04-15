package org.dromara.app.pj.domain;

import org.dromara.common.mybatis.core.domain.BaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 用户角色定义对象 pj_project_certificate
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("pj_project_certificate")
public class PjProjectCertificate extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 用户角色ID
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 项目id
     */
    private Long projectId;

    /**
     * 证书id
     */
    private Long certificateId;


}
