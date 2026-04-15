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
import org.dromara.app.tpl.domain.vo.TplTaskVo;
import org.dromara.app.tpl.domain.bo.TplTaskBo;
import org.dromara.app.tpl.service.ITplTaskService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 模板任务
 *
 * @author Lion Li
 * @date 2026-04-14
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/tpl/task")
public class TplTaskController extends BaseController {

    private final ITplTaskService tplTaskService;

    /**
     * 查询模板任务列表
     */
    @SaCheckPermission("tpl:task:list")
    @GetMapping("/list")
    public TableDataInfo<TplTaskVo> list(TplTaskBo bo, PageQuery pageQuery) {
        return tplTaskService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出模板任务列表
     */
    @SaCheckPermission("tpl:task:export")
    @Log(title = "模板任务", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(TplTaskBo bo, HttpServletResponse response) {
        List<TplTaskVo> list = tplTaskService.queryList(bo);
        ExcelUtil.exportExcel(list, "模板任务", TplTaskVo.class, response);
    }

    /**
     * 获取模板任务详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("tpl:task:query")
    @GetMapping("/{id}")
    public R<TplTaskVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(tplTaskService.queryById(id));
    }

    /**
     * 新增模板任务
     */
    @SaCheckPermission("tpl:task:add")
    @Log(title = "模板任务", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody TplTaskBo bo) {
        return toAjax(tplTaskService.insertByBo(bo));
    }

    /**
     * 修改模板任务
     */
    @SaCheckPermission("tpl:task:edit")
    @Log(title = "模板任务", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody TplTaskBo bo) {
        return toAjax(tplTaskService.updateByBo(bo));
    }

    /**
     * 删除模板任务
     *
     * @param ids 主键串
     */
    @SaCheckPermission("tpl:task:remove")
    @Log(title = "模板任务", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(tplTaskService.deleteWithValidByIds(List.of(ids), true));
    }
}
