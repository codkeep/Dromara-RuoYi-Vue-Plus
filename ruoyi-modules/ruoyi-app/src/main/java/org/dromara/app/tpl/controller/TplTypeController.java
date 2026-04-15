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
import org.dromara.app.tpl.domain.vo.TplTypeVo;
import org.dromara.app.tpl.domain.bo.TplTypeBo;
import org.dromara.app.tpl.service.ITplTypeService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 模板类型
 *
 * @author Lion Li
 * @date 2026-04-14
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/tpl/type")
public class TplTypeController extends BaseController {

    private final ITplTypeService tplTypeService;

    /**
     * 查询模板类型列表
     */
    @SaCheckPermission("tpl:type:list")
    @GetMapping("/list")
    public TableDataInfo<TplTypeVo> list(TplTypeBo bo, PageQuery pageQuery) {
        return tplTypeService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出模板类型列表
     */
    @SaCheckPermission("tpl:type:export")
    @Log(title = "模板类型", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(TplTypeBo bo, HttpServletResponse response) {
        List<TplTypeVo> list = tplTypeService.queryList(bo);
        ExcelUtil.exportExcel(list, "模板类型", TplTypeVo.class, response);
    }

    /**
     * 获取模板类型详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("tpl:type:query")
    @GetMapping("/{id}")
    public R<TplTypeVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(tplTypeService.queryById(id));
    }

    /**
     * 新增模板类型
     */
    @SaCheckPermission("tpl:type:add")
    @Log(title = "模板类型", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody TplTypeBo bo) {
        return toAjax(tplTypeService.insertByBo(bo));
    }

    /**
     * 修改模板类型
     */
    @SaCheckPermission("tpl:type:edit")
    @Log(title = "模板类型", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody TplTypeBo bo) {
        return toAjax(tplTypeService.updateByBo(bo));
    }

    /**
     * 删除模板类型
     *
     * @param ids 主键串
     */
    @SaCheckPermission("tpl:type:remove")
    @Log(title = "模板类型", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(tplTypeService.deleteWithValidByIds(List.of(ids), true));
    }
}
