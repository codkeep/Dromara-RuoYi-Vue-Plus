package org.dromara.app.pj.domain.bo;

import org.dromara.app.pj.domain.PjProjectUser;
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
 * 项目用户业务对象 pj_project_user
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = PjProjectUser.class, reverseConvertGenerate = false)
public class PjProjectUserBo extends BaseEntity {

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
     * 用户id
     */
    @NotNull(message = "用户id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long userId;

    /**
     * 人员类型
     */
    private String type;

    /**
     * 用户姓名
     */
    @NotBlank(message = "用户姓名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String name;

    /**
     * 身份证号
     */
    private String idCardNo;

    /**
     * 所属部门ID
     */
    private Long deptId;

    /**
     * 手机号
     */
    @NotBlank(message = "手机号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String mobile;

    /**
     * 入场时间
     */
    private Date entryTime;

    /**
     * 出场时间
     */
    private Date exitTime;

    /**
     * 电子邮箱
     */
    private String email;

    /**
     * 分包公司
     */
    private String company;

    /**
     * 是否创建系统账号
     */
    private Long isAccount;

    /**
     * 用户名
     */
    private String userName;

    /**
     * 密码
     */
    private String password;

    /**
     * 项目岗位id
     */
    private Long postId;

    /**
     * 用户状态 1:正常 0:删除 2:冻结
     */
    @NotNull(message = "用户状态 1:正常 0:删除 2:冻结不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long state;

    /**
     * 创建用户ID
     */
    private Long createUser;

    /**
     * 最近更新用户ID
     */
    private Long updateUser;


}
