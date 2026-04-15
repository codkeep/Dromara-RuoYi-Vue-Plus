package org.dromara.app.pj.domain.vo;

import org.dromara.app.pj.domain.PjPostPermission;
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
 * 模板岗位权限视图对象 pj_post_permission
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = PjPostPermission.class)
public class PjPostPermissionVo implements Serializable {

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

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    private String remark;


}
