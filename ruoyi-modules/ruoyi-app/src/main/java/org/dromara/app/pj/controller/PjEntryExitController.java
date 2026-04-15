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
import org.dromara.app.pj.domain.vo.PjEntryExitVo;
import org.dromara.app.pj.domain.bo.PjEntryExitBo;
import org.dromara.app.pj.service.IPjEntryExitService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 进出场记录
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/pj/entryExit")
public class PjEntryExitController extends BaseController {

    private final IPjEntryExitService pjEntryExitService;

    /**
     * 查询进出场记录列表
     */
    @SaCheckPermission("pj:entryExit:list")
    @GetMapping("/list")
    public TableDataInfo<PjEntryExitVo> list(PjEntryExitBo bo, PageQuery pageQuery) {
        return pjEntryExitService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出进出场记录列表
     */
    @SaCheckPermission("pj:entryExit:export")
    @Log(title = "进出场记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(PjEntryExitBo bo, HttpServletResponse response) {
        List<PjEntryExitVo> list = pjEntryExitService.queryList(bo);
        ExcelUtil.exportExcel(list, "进出场记录", PjEntryExitVo.class, response);
    }

    /**
     * 获取进出场记录详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("pj:entryExit:query")
    @GetMapping("/{id}")
    public R<PjEntryExitVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(pjEntryExitService.queryById(id));
    }

    /**
     * 新增进出场记录
     */
    @SaCheckPermission("pj:entryExit:add")
    @Log(title = "进出场记录", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody PjEntryExitBo bo) {
        return toAjax(pjEntryExitService.insertByBo(bo));
    }

    /**
     * 修改进出场记录
     */
    @SaCheckPermission("pj:entryExit:edit")
    @Log(title = "进出场记录", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PjEntryExitBo bo) {
        return toAjax(pjEntryExitService.updateByBo(bo));
    }

    /**
     * 删除进出场记录
     *
     * @param ids 主键串
     */
    @SaCheckPermission("pj:entryExit:remove")
    @Log(title = "进出场记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(pjEntryExitService.deleteWithValidByIds(List.of(ids), true));
    }
}
