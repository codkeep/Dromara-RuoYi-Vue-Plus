package org.dromara.app.pj.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.springframework.web.bind.annotation.*;
import org.springframework.validation.annotation.Validated;
import org.dromara.common.idempotent.annotation.RepeatSubmit;
import org.dromara.common.log.annotation.Log;
import org.dromara.common.web.core.BaseController;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.log.enums.BusinessType;
import org.dromara.common.excel.utils.ExcelUtil;
import org.dromara.app.pj.domain.vo.PjTaskRoleVo;
import org.dromara.app.pj.domain.bo.PjTaskRoleBo;
import org.dromara.app.pj.service.IPjTaskRoleService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 任务角色
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/pj/taskRole")
public class PjTaskRoleController extends BaseController {

    private final IPjTaskRoleService pjTaskRoleService;

    /**
     * 查询任务角色列表
     */
    @SaCheckPermission("pj:taskRole:list")
    @GetMapping("/list")
    public TableDataInfo<PjTaskRoleVo> list(PjTaskRoleBo bo, PageQuery pageQuery) {
        return pjTaskRoleService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出任务角色列表
     */
    @SaCheckPermission("pj:taskRole:export")
    @Log(title = "任务角色", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(PjTaskRoleBo bo, HttpServletResponse response) {
        List<PjTaskRoleVo> list = pjTaskRoleService.queryList(bo);
        ExcelUtil.exportExcel(list, "任务角色", PjTaskRoleVo.class, response);
    }

    /**
     * 获取任务角色详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("pj:taskRole:query")
    @GetMapping("/{id}")
    public R<PjTaskRoleVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(pjTaskRoleService.queryById(id));
    }

    /**
     * 新增任务角色
     */
    @SaCheckPermission("pj:taskRole:add")
    @Log(title = "任务角色", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody PjTaskRoleBo bo) {
        return toAjax(pjTaskRoleService.insertByBo(bo));
    }

    /**
     * 修改任务角色
     */
    @SaCheckPermission("pj:taskRole:edit")
    @Log(title = "任务角色", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PjTaskRoleBo bo) {
        return toAjax(pjTaskRoleService.updateByBo(bo));
    }

    /**
     * 删除任务角色
     *
     * @param ids 主键串
     */
    @SaCheckPermission("pj:taskRole:remove")
    @Log(title = "任务角色", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(pjTaskRoleService.deleteWithValidByIds(List.of(ids), true));
    }
}
