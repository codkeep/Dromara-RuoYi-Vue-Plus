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
import org.dromara.app.tpl.domain.vo.TplPostVo;
import org.dromara.app.tpl.domain.bo.TplPostBo;
import org.dromara.app.tpl.service.ITplPostService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 模板岗位
 *
 * @author Lion Li
 * @date 2026-04-14
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/tpl/post")
public class TplPostController extends BaseController {

    private final ITplPostService tplPostService;

    /**
     * 查询模板岗位列表
     */
    @SaCheckPermission("tpl:post:list")
    @GetMapping("/list")
    public TableDataInfo<TplPostVo> list(TplPostBo bo, PageQuery pageQuery) {
        return tplPostService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出模板岗位列表
     */
    @SaCheckPermission("tpl:post:export")
    @Log(title = "模板岗位", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(TplPostBo bo, HttpServletResponse response) {
        List<TplPostVo> list = tplPostService.queryList(bo);
        ExcelUtil.exportExcel(list, "模板岗位", TplPostVo.class, response);
    }

    /**
     * 获取模板岗位详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("tpl:post:query")
    @GetMapping("/{id}")
    public R<TplPostVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(tplPostService.queryById(id));
    }

    /**
     * 新增模板岗位
     */
    @SaCheckPermission("tpl:post:add")
    @Log(title = "模板岗位", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody TplPostBo bo) {
        return toAjax(tplPostService.insertByBo(bo));
    }

    /**
     * 修改模板岗位
     */
    @SaCheckPermission("tpl:post:edit")
    @Log(title = "模板岗位", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody TplPostBo bo) {
        return toAjax(tplPostService.updateByBo(bo));
    }

    /**
     * 删除模板岗位
     *
     * @param ids 主键串
     */
    @SaCheckPermission("tpl:post:remove")
    @Log(title = "模板岗位", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(tplPostService.deleteWithValidByIds(List.of(ids), true));
    }
}
