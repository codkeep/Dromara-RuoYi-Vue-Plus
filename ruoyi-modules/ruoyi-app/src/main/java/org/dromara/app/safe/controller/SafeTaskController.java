package org.dromara.app.safe.controller;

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
import org.dromara.app.safe.domain.vo.SafeTaskVo;
import org.dromara.app.safe.domain.vo.SafeTaskHistoryVo;
import org.dromara.app.safe.domain.bo.SafeTaskArchiveBo;
import org.dromara.app.safe.domain.bo.SafeTaskBo;
import org.dromara.app.safe.service.ISafeTaskService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 安全任务主
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/safe/task")
public class SafeTaskController extends BaseController {

    private final ISafeTaskService safeTaskService;

    /**
     * 查询安全任务主列表
     */
    @SaCheckPermission("safe:task:list")
    @GetMapping("/list")
    public TableDataInfo<SafeTaskVo> list(SafeTaskBo bo, PageQuery pageQuery) {
        return safeTaskService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询安全任务主历史列表
     */
    @SaCheckPermission("safe:task:list")
    @GetMapping("/history/list")
    public TableDataInfo<SafeTaskHistoryVo> historyList(SafeTaskBo bo, PageQuery pageQuery) {
        return safeTaskService.queryHistoryPageList(bo, pageQuery);
    }

    /**
     * 导出安全任务主列表
     */
    @SaCheckPermission("safe:task:export")
    @Log(title = "安全任务主", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(SafeTaskBo bo, HttpServletResponse response) {
        List<SafeTaskVo> list = safeTaskService.queryList(bo);
        ExcelUtil.exportExcel(list, "安全任务主", SafeTaskVo.class, response);
    }

    /**
     * 获取安全任务主详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("safe:task:query")
    @GetMapping("/{id}")
    public R<SafeTaskVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(safeTaskService.queryById(id));
    }

    /**
     * 获取安全任务主历史详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("safe:task:query")
    @GetMapping("/history/{id}")
    public R<SafeTaskHistoryVo> getHistoryInfo(@NotNull(message = "主键不能为空")
                                               @PathVariable Long id) {
        return R.ok(safeTaskService.queryHistoryById(id));
    }

    /**
     * 新增安全任务主
     */
    @SaCheckPermission("safe:task:add")
    @Log(title = "安全任务主", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody SafeTaskBo bo) {
        return toAjax(safeTaskService.insertByBo(bo));
    }

    /**
     * 归档安全任务主
     */
    @SaCheckPermission("safe:task:edit")
    @Log(title = "安全任务归档", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PostMapping("/archive")
    public R<Void> archive(@Validated @RequestBody SafeTaskArchiveBo bo) {
        return toAjax(safeTaskService.archiveByYear(bo.getYear()));
    }

    /**
     * 修改安全任务主
     */
    @SaCheckPermission("safe:task:edit")
    @Log(title = "安全任务主", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody SafeTaskBo bo) {
        return toAjax(safeTaskService.updateByBo(bo));
    }

    /**
     * 删除安全任务主
     *
     * @param ids 主键串
     */
    @SaCheckPermission("safe:task:remove")
    @Log(title = "安全任务主", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(safeTaskService.deleteWithValidByIds(List.of(ids), true));
    }
}
