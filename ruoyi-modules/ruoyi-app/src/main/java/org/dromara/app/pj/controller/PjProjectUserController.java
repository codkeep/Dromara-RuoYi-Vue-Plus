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
import org.dromara.app.pj.domain.vo.PjProjectUserVo;
import org.dromara.app.pj.domain.bo.PjProjectUserBo;
import org.dromara.app.pj.service.IPjProjectUserService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 项目用户
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/pj/projectUser")
public class PjProjectUserController extends BaseController {

    private final IPjProjectUserService pjProjectUserService;

    /**
     * 查询项目用户列表
     */
    @SaCheckPermission("pj:projectUser:list")
    @GetMapping("/list")
    public TableDataInfo<PjProjectUserVo> list(PjProjectUserBo bo, PageQuery pageQuery) {
        return pjProjectUserService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出项目用户列表
     */
    @SaCheckPermission("pj:projectUser:export")
    @Log(title = "项目用户", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(PjProjectUserBo bo, HttpServletResponse response) {
        List<PjProjectUserVo> list = pjProjectUserService.queryList(bo);
        ExcelUtil.exportExcel(list, "项目用户", PjProjectUserVo.class, response);
    }

    /**
     * 获取项目用户详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("pj:projectUser:query")
    @GetMapping("/{id}")
    public R<PjProjectUserVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(pjProjectUserService.queryById(id));
    }

    /**
     * 新增项目用户
     */
    @SaCheckPermission("pj:projectUser:add")
    @Log(title = "项目用户", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody PjProjectUserBo bo) {
        return toAjax(pjProjectUserService.insertByBo(bo));
    }

    /**
     * 修改项目用户
     */
    @SaCheckPermission("pj:projectUser:edit")
    @Log(title = "项目用户", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PjProjectUserBo bo) {
        return toAjax(pjProjectUserService.updateByBo(bo));
    }

    /**
     * 删除项目用户
     *
     * @param ids 主键串
     */
    @SaCheckPermission("pj:projectUser:remove")
    @Log(title = "项目用户", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(pjProjectUserService.deleteWithValidByIds(List.of(ids), true));
    }
}
