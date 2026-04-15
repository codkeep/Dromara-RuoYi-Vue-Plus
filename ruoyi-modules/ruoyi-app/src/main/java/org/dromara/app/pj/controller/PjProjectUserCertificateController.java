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
import org.dromara.app.pj.domain.vo.PjProjectUserCertificateVo;
import org.dromara.app.pj.domain.bo.PjProjectUserCertificateBo;
import org.dromara.app.pj.service.IPjProjectUserCertificateService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 人员证书
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/pj/projectUserCertificate")
public class PjProjectUserCertificateController extends BaseController {

    private final IPjProjectUserCertificateService pjProjectUserCertificateService;

    /**
     * 查询人员证书列表
     */
    @SaCheckPermission("pj:projectUserCertificate:list")
    @GetMapping("/list")
    public TableDataInfo<PjProjectUserCertificateVo> list(PjProjectUserCertificateBo bo, PageQuery pageQuery) {
        return pjProjectUserCertificateService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出人员证书列表
     */
    @SaCheckPermission("pj:projectUserCertificate:export")
    @Log(title = "人员证书", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(PjProjectUserCertificateBo bo, HttpServletResponse response) {
        List<PjProjectUserCertificateVo> list = pjProjectUserCertificateService.queryList(bo);
        ExcelUtil.exportExcel(list, "人员证书", PjProjectUserCertificateVo.class, response);
    }

    /**
     * 获取人员证书详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("pj:projectUserCertificate:query")
    @GetMapping("/{id}")
    public R<PjProjectUserCertificateVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(pjProjectUserCertificateService.queryById(id));
    }

    /**
     * 新增人员证书
     */
    @SaCheckPermission("pj:projectUserCertificate:add")
    @Log(title = "人员证书", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody PjProjectUserCertificateBo bo) {
        return toAjax(pjProjectUserCertificateService.insertByBo(bo));
    }

    /**
     * 修改人员证书
     */
    @SaCheckPermission("pj:projectUserCertificate:edit")
    @Log(title = "人员证书", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PjProjectUserCertificateBo bo) {
        return toAjax(pjProjectUserCertificateService.updateByBo(bo));
    }

    /**
     * 删除人员证书
     *
     * @param ids 主键串
     */
    @SaCheckPermission("pj:projectUserCertificate:remove")
    @Log(title = "人员证书", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(pjProjectUserCertificateService.deleteWithValidByIds(List.of(ids), true));
    }
}
