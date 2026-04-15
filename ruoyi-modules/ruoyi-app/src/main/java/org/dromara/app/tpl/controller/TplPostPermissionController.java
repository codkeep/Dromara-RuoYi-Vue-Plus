package org.dromara.app.tpl.controller;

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
import org.dromara.app.tpl.domain.vo.TplPostPermissionVo;
import org.dromara.app.tpl.domain.bo.TplPostPermissionBo;
import org.dromara.app.tpl.service.ITplPostPermissionService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 模板岗位权限
 *
 * @author Lion Li
 * @date 2026-04-14
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/tpl/postPermission")
public class TplPostPermissionController extends BaseController {

    private final ITplPostPermissionService tplPostPermissionService;

    /**
     * 查询模板岗位权限列表
     */
    @SaCheckPermission("tpl:postPermission:list")
    @GetMapping("/list")
    public TableDataInfo<TplPostPermissionVo> list(TplPostPermissionBo bo, PageQuery pageQuery) {
        return tplPostPermissionService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出模板岗位权限列表
     */
    @SaCheckPermission("tpl:postPermission:export")
    @Log(title = "模板岗位权限", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(TplPostPermissionBo bo, HttpServletResponse response) {
        List<TplPostPermissionVo> list = tplPostPermissionService.queryList(bo);
        ExcelUtil.exportExcel(list, "模板岗位权限", TplPostPermissionVo.class, response);
    }

    /**
     * 获取模板岗位权限详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("tpl:postPermission:query")
    @GetMapping("/{id}")
    public R<TplPostPermissionVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(tplPostPermissionService.queryById(id));
    }

    /**
     * 新增模板岗位权限
     */
    @SaCheckPermission("tpl:postPermission:add")
    @Log(title = "模板岗位权限", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody TplPostPermissionBo bo) {
        return toAjax(tplPostPermissionService.insertByBo(bo));
    }

    /**
     * 修改模板岗位权限
     */
    @SaCheckPermission("tpl:postPermission:edit")
    @Log(title = "模板岗位权限", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody TplPostPermissionBo bo) {
        return toAjax(tplPostPermissionService.updateByBo(bo));
    }

    /**
     * 删除模板岗位权限
     *
     * @param ids 主键串
     */
    @SaCheckPermission("tpl:postPermission:remove")
    @Log(title = "模板岗位权限", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(tplPostPermissionService.deleteWithValidByIds(List.of(ids), true));
    }
}
