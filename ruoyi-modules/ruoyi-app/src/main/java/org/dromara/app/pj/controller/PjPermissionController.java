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
import org.dromara.app.pj.domain.vo.PjPermissionVo;
import org.dromara.app.pj.domain.bo.PjPermissionBo;
import org.dromara.app.pj.service.IPjPermissionService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 项目权限
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/pj/permission")
public class PjPermissionController extends BaseController {

    private final IPjPermissionService pjPermissionService;

    /**
     * 查询项目权限列表
     */
    @SaCheckPermission("pj:permission:list")
    @GetMapping("/list")
    public TableDataInfo<PjPermissionVo> list(PjPermissionBo bo, PageQuery pageQuery) {
        return pjPermissionService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出项目权限列表
     */
    @SaCheckPermission("pj:permission:export")
    @Log(title = "项目权限", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(PjPermissionBo bo, HttpServletResponse response) {
        List<PjPermissionVo> list = pjPermissionService.queryList(bo);
        ExcelUtil.exportExcel(list, "项目权限", PjPermissionVo.class, response);
    }

    /**
     * 获取项目权限详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("pj:permission:query")
    @GetMapping("/{id}")
    public R<PjPermissionVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(pjPermissionService.queryById(id));
    }

    /**
     * 新增项目权限
     */
    @SaCheckPermission("pj:permission:add")
    @Log(title = "项目权限", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody PjPermissionBo bo) {
        return toAjax(pjPermissionService.insertByBo(bo));
    }

    /**
     * 修改项目权限
     */
    @SaCheckPermission("pj:permission:edit")
    @Log(title = "项目权限", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PjPermissionBo bo) {
        return toAjax(pjPermissionService.updateByBo(bo));
    }

    /**
     * 删除项目权限
     *
     * @param ids 主键串
     */
    @SaCheckPermission("pj:permission:remove")
    @Log(title = "项目权限", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(pjPermissionService.deleteWithValidByIds(List.of(ids), true));
    }
}
