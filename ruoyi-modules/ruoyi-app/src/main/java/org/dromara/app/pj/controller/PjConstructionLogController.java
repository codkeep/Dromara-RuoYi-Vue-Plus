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
import org.dromara.app.pj.domain.vo.PjConstructionLogVo;
import org.dromara.app.pj.domain.bo.PjConstructionLogBo;
import org.dromara.app.pj.service.IPjConstructionLogService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 施工日志
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/pj/constructionLog")
public class PjConstructionLogController extends BaseController {

    private final IPjConstructionLogService pjConstructionLogService;

    /**
     * 查询施工日志列表
     */
    @SaCheckPermission("pj:constructionLog:list")
    @GetMapping("/list")
    public TableDataInfo<PjConstructionLogVo> list(PjConstructionLogBo bo, PageQuery pageQuery) {
        return pjConstructionLogService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出施工日志列表
     */
    @SaCheckPermission("pj:constructionLog:export")
    @Log(title = "施工日志", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(PjConstructionLogBo bo, HttpServletResponse response) {
        List<PjConstructionLogVo> list = pjConstructionLogService.queryList(bo);
        ExcelUtil.exportExcel(list, "施工日志", PjConstructionLogVo.class, response);
    }

    /**
     * 获取施工日志详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("pj:constructionLog:query")
    @GetMapping("/{id}")
    public R<PjConstructionLogVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(pjConstructionLogService.queryById(id));
    }

    /**
     * 新增施工日志
     */
    @SaCheckPermission("pj:constructionLog:add")
    @Log(title = "施工日志", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody PjConstructionLogBo bo) {
        return toAjax(pjConstructionLogService.insertByBo(bo));
    }

    /**
     * 修改施工日志
     */
    @SaCheckPermission("pj:constructionLog:edit")
    @Log(title = "施工日志", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PjConstructionLogBo bo) {
        return toAjax(pjConstructionLogService.updateByBo(bo));
    }

    /**
     * 删除施工日志
     *
     * @param ids 主键串
     */
    @SaCheckPermission("pj:constructionLog:remove")
    @Log(title = "施工日志", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(pjConstructionLogService.deleteWithValidByIds(List.of(ids), true));
    }
}
