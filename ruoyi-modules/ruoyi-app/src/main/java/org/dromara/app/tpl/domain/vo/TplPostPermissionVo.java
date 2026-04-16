package org.dromara.app.tpl.domain.vo;

import jakarta.validation.constraints.NotNull;
import org.dromara.app.tpl.domain.TplPostPermission;
import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;



/**
 * 模板岗位权限视图对象 tpl_post_permission
 *
 * @author Lion Li
 * @date 2026-04-14
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = TplPostPermission.class)
public class TplPostPermissionVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @ExcelProperty(value = "主键ID")
    private Long id;

    /**
     * 岗位id
     */
    @ExcelProperty(value = "岗位id")
    private Long postId;

    /**
     * 权限id
     */
    @ExcelProperty(value = "权限id")
    private Long permissionId;

    @ExcelProperty(value = "权限分类id")
    private Long type;

    /**
     * 状态 1:正常 0:删除
     */
    @ExcelProperty(value = "状态 1:正常 0:删除")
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
