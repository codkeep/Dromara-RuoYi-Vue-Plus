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
import org.dromara.app.tpl.domain.vo.TplStageVo;
import org.dromara.app.tpl.domain.bo.TplStageBo;
import org.dromara.app.tpl.service.ITplStageService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 模板阶段
 *
 * @author Lion Li
 * @date 2026-04-14
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/tpl/stage")
public class TplStageController extends BaseController {

    private final ITplStageService tplStageService;

    /**
     * 查询模板阶段列表
     */
    @SaCheckPermission("tpl:stage:list")
    @GetMapping("/list")
    public TableDataInfo<TplStageVo> list(TplStageBo bo, PageQuery pageQuery) {
        return tplStageService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出模板阶段列表
     */
    @SaCheckPermission("tpl:stage:export")
    @Log(title = "模板阶段", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(TplStageBo bo, HttpServletResponse response) {
        List<TplStageVo> list = tplStageService.queryList(bo);
        ExcelUtil.exportExcel(list, "模板阶段", TplStageVo.class, response);
    }

    /**
     * 获取模板阶段详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("tpl:stage:query")
    @GetMapping("/{id}")
    public R<TplStageVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(tplStageService.queryById(id));
    }

    /**
     * 新增模板阶段
     */
    @SaCheckPermission("tpl:stage:add")
    @Log(title = "模板阶段", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody TplStageBo bo) {
        return toAjax(tplStageService.insertByBo(bo));
    }

    /**
     * 修改模板阶段
     */
    @SaCheckPermission("tpl:stage:edit")
    @Log(title = "模板阶段", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody TplStageBo bo) {
        return toAjax(tplStageService.updateByBo(bo));
    }

    /**
     * 删除模板阶段
     *
     * @param ids 主键串
     */
    @SaCheckPermission("tpl:stage:remove")
    @Log(title = "模板阶段", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(tplStageService.deleteWithValidByIds(List.of(ids), true));
    }
}
