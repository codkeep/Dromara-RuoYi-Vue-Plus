package org.dromara.app.co.controller;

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
import org.dromara.app.co.domain.vo.CoRelatedPartyVo;
import org.dromara.app.co.domain.bo.CoRelatedPartyBo;
import org.dromara.app.co.service.ICoRelatedPartyService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 相关方信息
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/co/relatedParty")
public class CoRelatedPartyController extends BaseController {

    private final ICoRelatedPartyService coRelatedPartyService;

    /**
     * 查询相关方信息列表
     */
    @SaCheckPermission("co:relatedParty:list")
    @GetMapping("/list")
    public TableDataInfo<CoRelatedPartyVo> list(CoRelatedPartyBo bo, PageQuery pageQuery) {
        return coRelatedPartyService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出相关方信息列表
     */
    @SaCheckPermission("co:relatedParty:export")
    @Log(title = "相关方信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(CoRelatedPartyBo bo, HttpServletResponse response) {
        List<CoRelatedPartyVo> list = coRelatedPartyService.queryList(bo);
        ExcelUtil.exportExcel(list, "相关方信息", CoRelatedPartyVo.class, response);
    }

    /**
     * 获取相关方信息详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("co:relatedParty:query")
    @GetMapping("/{id}")
    public R<CoRelatedPartyVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(coRelatedPartyService.queryById(id));
    }

    /**
     * 新增相关方信息
     */
    @SaCheckPermission("co:relatedParty:add")
    @Log(title = "相关方信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody CoRelatedPartyBo bo) {
        return toAjax(coRelatedPartyService.insertByBo(bo));
    }

    /**
     * 修改相关方信息
     */
    @SaCheckPermission("co:relatedParty:edit")
    @Log(title = "相关方信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody CoRelatedPartyBo bo) {
        return toAjax(coRelatedPartyService.updateByBo(bo));
    }

    /**
     * 删除相关方信息
     *
     * @param ids 主键串
     */
    @SaCheckPermission("co:relatedParty:remove")
    @Log(title = "相关方信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(coRelatedPartyService.deleteWithValidByIds(List.of(ids), true));
    }
}
