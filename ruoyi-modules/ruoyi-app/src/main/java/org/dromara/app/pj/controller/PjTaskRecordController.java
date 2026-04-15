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
import org.dromara.app.pj.domain.vo.PjTaskRecordVo;
import org.dromara.app.pj.domain.bo.PjTaskRecordBo;
import org.dromara.app.pj.service.IPjTaskRecordService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 任务处理记录
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/pj/taskRecord")
public class PjTaskRecordController extends BaseController {

    private final IPjTaskRecordService pjTaskRecordService;

    /**
     * 查询任务处理记录列表
     */
    @SaCheckPermission("pj:taskRecord:list")
    @GetMapping("/list")
    public TableDataInfo<PjTaskRecordVo> list(PjTaskRecordBo bo, PageQuery pageQuery) {
        return pjTaskRecordService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出任务处理记录列表
     */
    @SaCheckPermission("pj:taskRecord:export")
    @Log(title = "任务处理记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(PjTaskRecordBo bo, HttpServletResponse response) {
        List<PjTaskRecordVo> list = pjTaskRecordService.queryList(bo);
        ExcelUtil.exportExcel(list, "任务处理记录", PjTaskRecordVo.class, response);
    }

    /**
     * 获取任务处理记录详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("pj:taskRecord:query")
    @GetMapping("/{id}")
    public R<PjTaskRecordVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(pjTaskRecordService.queryById(id));
    }

    /**
     * 新增任务处理记录
     */
    @SaCheckPermission("pj:taskRecord:add")
    @Log(title = "任务处理记录", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody PjTaskRecordBo bo) {
        return toAjax(pjTaskRecordService.insertByBo(bo));
    }

    /**
     * 修改任务处理记录
     */
    @SaCheckPermission("pj:taskRecord:edit")
    @Log(title = "任务处理记录", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PjTaskRecordBo bo) {
        return toAjax(pjTaskRecordService.updateByBo(bo));
    }

    /**
     * 删除任务处理记录
     *
     * @param ids 主键串
     */
    @SaCheckPermission("pj:taskRecord:remove")
    @Log(title = "任务处理记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(pjTaskRecordService.deleteWithValidByIds(List.of(ids), true));
    }
}
