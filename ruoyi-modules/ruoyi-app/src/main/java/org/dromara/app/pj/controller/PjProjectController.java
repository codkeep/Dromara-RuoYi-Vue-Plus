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
import org.dromara.app.pj.domain.vo.PjProjectVo;
import org.dromara.app.pj.domain.bo.PjProjectBo;
import org.dromara.app.pj.service.IPjProjectService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 项目信息
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/pj/project")
public class PjProjectController extends BaseController {

    private final IPjProjectService pjProjectService;

    /**
     * 查询项目信息列表
     */
    @SaCheckPermission("pj:project:list")
    @GetMapping("/list")
    public TableDataInfo<PjProjectVo> list(PjProjectBo bo, PageQuery pageQuery) {
        return pjProjectService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出项目信息列表
     */
    @SaCheckPermission("pj:project:export")
    @Log(title = "项目信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(PjProjectBo bo, HttpServletResponse response) {
        List<PjProjectVo> list = pjProjectService.queryList(bo);
        ExcelUtil.exportExcel(list, "项目信息", PjProjectVo.class, response);
    }

    /**
     * 获取项目信息详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("pj:project:query")
    @GetMapping("/{id}")
    public R<PjProjectVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(pjProjectService.queryById(id));
    }

    /**
     * 新增项目信息
     */
    @SaCheckPermission("pj:project:add")
    @Log(title = "项目信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody PjProjectBo bo) {
        return toAjax(pjProjectService.insertByBo(bo));
    }

    /**
     * 修改项目信息
     */
    @SaCheckPermission("pj:project:edit")
    @Log(title = "项目信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PjProjectBo bo) {
        return toAjax(pjProjectService.updateByBo(bo));
    }

    /**
     * 删除项目信息
     *
     * @param ids 主键串
     */
    @SaCheckPermission("pj:project:remove")
    @Log(title = "项目信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(pjProjectService.deleteWithValidByIds(List.of(ids), true));
    }
}
