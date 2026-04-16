package org.dromara.app.co.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.dromara.app.co.domain.bo.CoRelatedPartyQualificationBo;
import org.dromara.app.co.domain.vo.CoRelatedPartyQualificationVo;
import org.dromara.app.co.service.ICoRelatedPartyQualificationService;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.excel.utils.ExcelUtil;
import org.dromara.common.idempotent.annotation.RepeatSubmit;
import org.dromara.common.log.annotation.Log;
import org.dromara.common.log.enums.BusinessType;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.web.core.BaseController;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 相关方资质证书
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/co/relatedPartyQualification")
public class CoRelatedPartyQualificationController extends BaseController {

    private final ICoRelatedPartyQualificationService qualificationService;

    @SaCheckPermission("co:relatedParty:query")
    @GetMapping("/list")
    public TableDataInfo<CoRelatedPartyQualificationVo> list(CoRelatedPartyQualificationBo bo, PageQuery pageQuery) {
        return qualificationService.queryPageList(bo, pageQuery);
    }

    @SaCheckPermission("co:relatedParty:export")
    @Log(title = "相关方资质证书", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(CoRelatedPartyQualificationBo bo, HttpServletResponse response) {
        List<CoRelatedPartyQualificationVo> list = qualificationService.queryList(bo);
        ExcelUtil.exportExcel(list, "相关方资质证书", CoRelatedPartyQualificationVo.class, response);
    }

    @SaCheckPermission("co:relatedParty:query")
    @GetMapping("/{id}")
    public R<CoRelatedPartyQualificationVo> getInfo(@PathVariable Long id) {
        return R.ok(qualificationService.queryById(id));
    }

    @SaCheckPermission("co:relatedParty:add")
    @Log(title = "相关方资质证书", businessType = BusinessType.INSERT)
    @RepeatSubmit
    @PostMapping
    public R<Void> add(@Validated(AddGroup.class) @RequestBody CoRelatedPartyQualificationBo bo) {
        return toAjax(qualificationService.insertByBo(bo));
    }

    @SaCheckPermission("co:relatedParty:edit")
    @Log(title = "相关方资质证书", businessType = BusinessType.UPDATE)
    @RepeatSubmit
    @PutMapping
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody CoRelatedPartyQualificationBo bo) {
        return toAjax(qualificationService.updateByBo(bo));
    }

    @SaCheckPermission("co:relatedParty:remove")
    @Log(title = "相关方资质证书", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty @PathVariable Long[] ids) {
        return toAjax(qualificationService.deleteWithValidByIds(List.of(ids), true));
    }
}
