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
import org.dromara.app.safe.domain.vo.SafeTaskExecuteVo;
import org.dromara.app.safe.domain.vo.SafeTaskExecuteHistoryVo;
import org.dromara.app.safe.domain.bo.SafeTaskExecuteBo;
import org.dromara.app.safe.service.ISafeTaskExecuteService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 安全任务执行记录
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/safe/taskExecute")
public class SafeTaskExecuteController extends BaseController {

    private final ISafeTaskExecuteService safeTaskExecuteService;

    /**
     * 查询安全任务执行记录列表
     */
    @SaCheckPermission("safe:taskExecute:list")
    @GetMapping("/list")
    public TableDataInfo<SafeTaskExecuteVo> list(SafeTaskExecuteBo bo, PageQuery pageQuery) {
        return safeTaskExecuteService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询安全任务执行记录历史列表
     */
    @SaCheckPermission("safe:taskExecute:list")
    @GetMapping("/history/list")
    public TableDataInfo<SafeTaskExecuteHistoryVo> historyList(SafeTaskExecuteBo bo, PageQuery pageQuery) {
        return safeTaskExecuteService.queryHistoryPageList(bo, pageQuery);
    }

    /**
     * 导出安全任务执行记录列表
     */
    @SaCheckPermission("safe:taskExecute:export")
    @Log(title = "安全任务执行记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(SafeTaskExecuteBo bo, HttpServletResponse response) {
        List<SafeTaskExecuteVo> list = safeTaskExecuteService.queryList(bo);
        ExcelUtil.exportExcel(list, "安全任务执行记录", SafeTaskExecuteVo.class, response);
    }

    /**
     * 获取安全任务执行记录详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("safe:taskExecute:query")
    @GetMapping("/{id}")
    public R<SafeTaskExecuteVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(safeTaskExecuteService.queryById(id));
    }

    /**
     * 新增安全任务执行记录
     */
    @SaCheckPermission("safe:taskExecute:add")
    @Log(title = "安全任务执行记录", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody SafeTaskExecuteBo bo) {
        return toAjax(safeTaskExecuteService.insertByBo(bo));
    }

    /**
     * 修改安全任务执行记录
     */
    @SaCheckPermission("safe:taskExecute:edit")
    @Log(title = "安全任务执行记录", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody SafeTaskExecuteBo bo) {
        return toAjax(safeTaskExecuteService.updateByBo(bo));
    }

    /**
     * 删除安全任务执行记录
     *
     * @param ids 主键串
     */
    @SaCheckPermission("safe:taskExecute:remove")
    @Log(title = "安全任务执行记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(safeTaskExecuteService.deleteWithValidByIds(List.of(ids), true));
    }
}
