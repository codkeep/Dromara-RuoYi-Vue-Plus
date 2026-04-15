package org.dromara.app.pj.domain;

import org.dromara.common.mybatis.core.domain.BaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 项目用户对象 pj_project_user
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("pj_project_user")
public class PjProjectUser extends BaseEntity {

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
     * 用户id
     */
    private Long userId;

    /**
     * 人员类型
     */
    private String type;

    /**
     * 用户姓名
     */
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
    private Long state;

    /**
     * 版本号
     */
    @Version
    private Long version;

    /**
     * 创建用户ID
     */
    private Long createUser;

    /**
     * 最近更新用户ID
     */
    private Long updateUser;


}
