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
import org.dromara.app.tpl.domain.vo.TplTemplateVo;
import org.dromara.app.tpl.domain.bo.TplTemplateBo;
import org.dromara.app.tpl.service.ITplTemplateService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 模板
 *
 * @author Lion Li
 * @date 2026-04-14
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/tpl/template")
public class TplTemplateController extends BaseController {

    private final ITplTemplateService tplTemplateService;

    /**
     * 查询模板列表
     */
    @SaCheckPermission("tpl:template:list")
    @GetMapping("/list")
    public TableDataInfo<TplTemplateVo> list(TplTemplateBo bo, PageQuery pageQuery) {
        return tplTemplateService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出模板列表
     */
    @SaCheckPermission("tpl:template:export")
    @Log(title = "模板", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(TplTemplateBo bo, HttpServletResponse response) {
        List<TplTemplateVo> list = tplTemplateService.queryList(bo);
        ExcelUtil.exportExcel(list, "模板", TplTemplateVo.class, response);
    }

    /**
     * 获取模板详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("tpl:template:query")
    @GetMapping("/{id}")
    public R<TplTemplateVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(tplTemplateService.queryById(id));
    }

    /**
     * 新增模板
     */
    @SaCheckPermission("tpl:template:add")
    @Log(title = "模板", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody TplTemplateBo bo) {
        return toAjax(tplTemplateService.insertByBo(bo));
    }

    /**
     * 修改模板
     */
    @SaCheckPermission("tpl:template:edit")
    @Log(title = "模板", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody TplTemplateBo bo) {
        return toAjax(tplTemplateService.updateByBo(bo));
    }

    /**
     * 删除模板
     *
     * @param ids 主键串
     */
    @SaCheckPermission("tpl:template:remove")
    @Log(title = "模板", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(tplTemplateService.deleteWithValidByIds(List.of(ids), true));
    }
}
