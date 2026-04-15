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
import org.dromara.app.pj.domain.vo.PjPostPermissionVo;
import org.dromara.app.pj.domain.bo.PjPostPermissionBo;
import org.dromara.app.pj.service.IPjPostPermissionService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 模板岗位权限
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/pj/postPermission")
public class PjPostPermissionController extends BaseController {

    private final IPjPostPermissionService pjPostPermissionService;

    /**
     * 查询模板岗位权限列表
     */
    @SaCheckPermission("pj:postPermission:list")
    @GetMapping("/list")
    public TableDataInfo<PjPostPermissionVo> list(PjPostPermissionBo bo, PageQuery pageQuery) {
        return pjPostPermissionService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出模板岗位权限列表
     */
    @SaCheckPermission("pj:postPermission:export")
    @Log(title = "模板岗位权限", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(PjPostPermissionBo bo, HttpServletResponse response) {
        List<PjPostPermissionVo> list = pjPostPermissionService.queryList(bo);
        ExcelUtil.exportExcel(list, "模板岗位权限", PjPostPermissionVo.class, response);
    }

    /**
     * 获取模板岗位权限详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("pj:postPermission:query")
    @GetMapping("/{id}")
    public R<PjPostPermissionVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(pjPostPermissionService.queryById(id));
    }

    /**
     * 新增模板岗位权限
     */
    @SaCheckPermission("pj:postPermission:add")
    @Log(title = "模板岗位权限", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody PjPostPermissionBo bo) {
        return toAjax(pjPostPermissionService.insertByBo(bo));
    }

    /**
     * 修改模板岗位权限
     */
    @SaCheckPermission("pj:postPermission:edit")
    @Log(title = "模板岗位权限", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PjPostPermissionBo bo) {
        return toAjax(pjPostPermissionService.updateByBo(bo));
    }

    /**
     * 删除模板岗位权限
     *
     * @param ids 主键串
     */
    @SaCheckPermission("pj:postPermission:remove")
    @Log(title = "模板岗位权限", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(pjPostPermissionService.deleteWithValidByIds(List.of(ids), true));
    }
}
