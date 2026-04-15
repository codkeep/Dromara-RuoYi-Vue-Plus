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
import org.dromara.app.pj.domain.vo.PjChangeRecordVo;
import org.dromara.app.pj.domain.bo.PjChangeRecordBo;
import org.dromara.app.pj.service.IPjChangeRecordService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 项目变更记录
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/pj/changeRecord")
public class PjChangeRecordController extends BaseController {

    private final IPjChangeRecordService pjChangeRecordService;

    /**
     * 查询项目变更记录列表
     */
    @SaCheckPermission("pj:changeRecord:list")
    @GetMapping("/list")
    public TableDataInfo<PjChangeRecordVo> list(PjChangeRecordBo bo, PageQuery pageQuery) {
        return pjChangeRecordService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出项目变更记录列表
     */
    @SaCheckPermission("pj:changeRecord:export")
    @Log(title = "项目变更记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(PjChangeRecordBo bo, HttpServletResponse response) {
        List<PjChangeRecordVo> list = pjChangeRecordService.queryList(bo);
        ExcelUtil.exportExcel(list, "项目变更记录", PjChangeRecordVo.class, response);
    }

    /**
     * 获取项目变更记录详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("pj:changeRecord:query")
    @GetMapping("/{id}")
    public R<PjChangeRecordVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(pjChangeRecordService.queryById(id));
    }

    /**
     * 新增项目变更记录
     */
    @SaCheckPermission("pj:changeRecord:add")
    @Log(title = "项目变更记录", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody PjChangeRecordBo bo) {
        return toAjax(pjChangeRecordService.insertByBo(bo));
    }

    /**
     * 修改项目变更记录
     */
    @SaCheckPermission("pj:changeRecord:edit")
    @Log(title = "项目变更记录", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PjChangeRecordBo bo) {
        return toAjax(pjChangeRecordService.updateByBo(bo));
    }

    /**
     * 删除项目变更记录
     *
     * @param ids 主键串
     */
    @SaCheckPermission("pj:changeRecord:remove")
    @Log(title = "项目变更记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(pjChangeRecordService.deleteWithValidByIds(List.of(ids), true));
    }
}
