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
import org.dromara.app.pj.domain.vo.PjProjectProgressVo;
import org.dromara.app.pj.domain.bo.PjProjectProgressBo;
import org.dromara.app.pj.service.IPjProjectProgressService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 项目进度
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/pj/projectProgress")
public class PjProjectProgressController extends BaseController {

    private final IPjProjectProgressService pjProjectProgressService;

    /**
     * 查询项目进度列表
     */
    @SaCheckPermission("pj:projectProgress:list")
    @GetMapping("/list")
    public TableDataInfo<PjProjectProgressVo> list(PjProjectProgressBo bo, PageQuery pageQuery) {
        return pjProjectProgressService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出项目进度列表
     */
    @SaCheckPermission("pj:projectProgress:export")
    @Log(title = "项目进度", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(PjProjectProgressBo bo, HttpServletResponse response) {
        List<PjProjectProgressVo> list = pjProjectProgressService.queryList(bo);
        ExcelUtil.exportExcel(list, "项目进度", PjProjectProgressVo.class, response);
    }

    /**
     * 获取项目进度详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("pj:projectProgress:query")
    @GetMapping("/{id}")
    public R<PjProjectProgressVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(pjProjectProgressService.queryById(id));
    }

    /**
     * 新增项目进度
     */
    @SaCheckPermission("pj:projectProgress:add")
    @Log(title = "项目进度", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody PjProjectProgressBo bo) {
        return toAjax(pjProjectProgressService.insertByBo(bo));
    }

    /**
     * 修改项目进度
     */
    @SaCheckPermission("pj:projectProgress:edit")
    @Log(title = "项目进度", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PjProjectProgressBo bo) {
        return toAjax(pjProjectProgressService.updateByBo(bo));
    }

    /**
     * 删除项目进度
     *
     * @param ids 主键串
     */
    @SaCheckPermission("pj:projectProgress:remove")
    @Log(title = "项目进度", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(pjProjectProgressService.deleteWithValidByIds(List.of(ids), true));
    }
}
