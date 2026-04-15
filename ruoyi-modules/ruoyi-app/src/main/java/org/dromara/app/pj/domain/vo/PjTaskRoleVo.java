package org.dromara.app.pj.domain.vo;

import org.dromara.app.pj.domain.PjTaskRole;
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
 * 任务角色视图对象 pj_task_role
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = PjTaskRole.class)
public class PjTaskRoleVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 用户角色ID
     */
    @ExcelProperty(value = "用户角色ID")
    private Long id;

    /**
     * 任务id
     */
    @ExcelProperty(value = "任务id")
    private Long taskId;

    /**
     * 角色id
     */
    @ExcelProperty(value = "角色id")
    private Long roleId;


}
