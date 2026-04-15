package org.dromara.app.co.controller;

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
import org.dromara.app.co.domain.vo.CoSubcontractorEvaluationVo;
import org.dromara.app.co.domain.bo.CoSubcontractorEvaluationBo;
import org.dromara.app.co.service.ICoSubcontractorEvaluationService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 分包商综合评价
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/co/subcontractorEvaluation")
public class CoSubcontractorEvaluationController extends BaseController {

    private final ICoSubcontractorEvaluationService coSubcontractorEvaluationService;

    /**
     * 查询分包商综合评价列表
     */
    @SaCheckPermission("co:subcontractorEvaluation:list")
    @GetMapping("/list")
    public TableDataInfo<CoSubcontractorEvaluationVo> list(CoSubcontractorEvaluationBo bo, PageQuery pageQuery) {
        return coSubcontractorEvaluationService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出分包商综合评价列表
     */
    @SaCheckPermission("co:subcontractorEvaluation:export")
    @Log(title = "分包商综合评价", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(CoSubcontractorEvaluationBo bo, HttpServletResponse response) {
        List<CoSubcontractorEvaluationVo> list = coSubcontractorEvaluationService.queryList(bo);
        ExcelUtil.exportExcel(list, "分包商综合评价", CoSubcontractorEvaluationVo.class, response);
    }

    /**
     * 获取分包商综合评价详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("co:subcontractorEvaluation:query")
    @GetMapping("/{id}")
    public R<CoSubcontractorEvaluationVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(coSubcontractorEvaluationService.queryById(id));
    }

    /**
     * 新增分包商综合评价
     */
    @SaCheckPermission("co:subcontractorEvaluation:add")
    @Log(title = "分包商综合评价", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody CoSubcontractorEvaluationBo bo) {
        return toAjax(coSubcontractorEvaluationService.insertByBo(bo));
    }

    /**
     * 修改分包商综合评价
     */
    @SaCheckPermission("co:subcontractorEvaluation:edit")
    @Log(title = "分包商综合评价", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody CoSubcontractorEvaluationBo bo) {
        return toAjax(coSubcontractorEvaluationService.updateByBo(bo));
    }

    /**
     * 删除分包商综合评价
     *
     * @param ids 主键串
     */
    @SaCheckPermission("co:subcontractorEvaluation:remove")
    @Log(title = "分包商综合评价", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(coSubcontractorEvaluationService.deleteWithValidByIds(List.of(ids), true));
    }
}
