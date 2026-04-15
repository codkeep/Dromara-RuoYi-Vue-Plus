package org.dromara.app.pj.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.app.pj.domain.PjProjectUser;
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
 * 项目用户视图对象 pj_project_user
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = PjProjectUser.class)
public class PjProjectUserVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 用户角色ID
     */
    @ExcelProperty(value = "用户角色ID")
    private Long id;

    /**
     * 项目id
     */
    @ExcelProperty(value = "项目id")
    private Long projectId;

    /**
     * 用户id
     */
    @ExcelProperty(value = "用户id")
    private Long userId;

    /**
     * 人员类型
     */
    @ExcelProperty(value = "人员类型")
    private String type;

    /**
     * 用户姓名
     */
    @ExcelProperty(value = "用户姓名")
    private String name;

    /**
     * 身份证号
     */
    @ExcelProperty(value = "身份证号")
    private String idCardNo;

    /**
     * 所属部门ID
     */
    @ExcelProperty(value = "所属部门ID")
    private Long deptId;

    /**
     * 手机号
     */
    @ExcelProperty(value = "手机号")
    private String mobile;

    /**
     * 入场时间
     */
    @ExcelProperty(value = "入场时间")
    private Date entryTime;

    /**
     * 出场时间
     */
    @ExcelProperty(value = "出场时间")
    private Date exitTime;

    /**
     * 电子邮箱
     */
    @ExcelProperty(value = "电子邮箱")
    private String email;

    /**
     * 分包公司
     */
    @ExcelProperty(value = "分包公司")
    private String company;

    /**
     * 是否创建系统账号
     */
    @ExcelProperty(value = "是否创建系统账号")
    private Long isAccount;

    /**
     * 用户名
     */
    @ExcelProperty(value = "用户名")
    private String userName;

    /**
     * 密码
     */
    @ExcelProperty(value = "密码")
    private String password;

    /**
     * 项目岗位id
     */
    @ExcelProperty(value = "项目岗位id")
    private Long postId;

    /**
     * 用户状态 1:正常 0:删除 2:冻结
     */
    @ExcelProperty(value = "用户状态 1:正常 0:删除 2:冻结")
    private Long state;

    /**
     * 创建用户ID
     */
    @ExcelProperty(value = "创建用户ID")
    private Long createUser;

    /**
     * 最近更新用户ID
     */
    @ExcelProperty(value = "最近更新用户ID")
    private Long updateUser;


}
