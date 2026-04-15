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
import org.dromara.app.pj.domain.vo.PjTaskVo;
import org.dromara.app.pj.domain.bo.PjTaskBo;
import org.dromara.app.pj.service.IPjTaskService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 任务主
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/pj/task")
public class PjTaskController extends BaseController {

    private final IPjTaskService pjTaskService;

    /**
     * 查询任务主列表
     */
    @SaCheckPermission("pj:task:list")
    @GetMapping("/list")
    public TableDataInfo<PjTaskVo> list(PjTaskBo bo, PageQuery pageQuery) {
        return pjTaskService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出任务主列表
     */
    @SaCheckPermission("pj:task:export")
    @Log(title = "任务主", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(PjTaskBo bo, HttpServletResponse response) {
        List<PjTaskVo> list = pjTaskService.queryList(bo);
        ExcelUtil.exportExcel(list, "任务主", PjTaskVo.class, response);
    }

    /**
     * 获取任务主详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("pj:task:query")
    @GetMapping("/{id}")
    public R<PjTaskVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(pjTaskService.queryById(id));
    }

    /**
     * 新增任务主
     */
    @SaCheckPermission("pj:task:add")
    @Log(title = "任务主", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody PjTaskBo bo) {
        return toAjax(pjTaskService.insertByBo(bo));
    }

    /**
     * 修改任务主
     */
    @SaCheckPermission("pj:task:edit")
    @Log(title = "任务主", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PjTaskBo bo) {
        return toAjax(pjTaskService.updateByBo(bo));
    }

    /**
     * 删除任务主
     *
     * @param ids 主键串
     */
    @SaCheckPermission("pj:task:remove")
    @Log(title = "任务主", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(pjTaskService.deleteWithValidByIds(List.of(ids), true));
    }
}
