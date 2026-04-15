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
import org.dromara.app.pj.domain.vo.PjProjectCertificateVo;
import org.dromara.app.pj.domain.bo.PjProjectCertificateBo;
import org.dromara.app.pj.service.IPjProjectCertificateService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 用户角色定义
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/pj/projectCertificate")
public class PjProjectCertificateController extends BaseController {

    private final IPjProjectCertificateService pjProjectCertificateService;

    /**
     * 查询用户角色定义列表
     */
    @SaCheckPermission("pj:projectCertificate:list")
    @GetMapping("/list")
    public TableDataInfo<PjProjectCertificateVo> list(PjProjectCertificateBo bo, PageQuery pageQuery) {
        return pjProjectCertificateService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出用户角色定义列表
     */
    @SaCheckPermission("pj:projectCertificate:export")
    @Log(title = "用户角色定义", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(PjProjectCertificateBo bo, HttpServletResponse response) {
        List<PjProjectCertificateVo> list = pjProjectCertificateService.queryList(bo);
        ExcelUtil.exportExcel(list, "用户角色定义", PjProjectCertificateVo.class, response);
    }

    /**
     * 获取用户角色定义详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("pj:projectCertificate:query")
    @GetMapping("/{id}")
    public R<PjProjectCertificateVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(pjProjectCertificateService.queryById(id));
    }

    /**
     * 新增用户角色定义
     */
    @SaCheckPermission("pj:projectCertificate:add")
    @Log(title = "用户角色定义", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody PjProjectCertificateBo bo) {
        return toAjax(pjProjectCertificateService.insertByBo(bo));
    }

    /**
     * 修改用户角色定义
     */
    @SaCheckPermission("pj:projectCertificate:edit")
    @Log(title = "用户角色定义", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PjProjectCertificateBo bo) {
        return toAjax(pjProjectCertificateService.updateByBo(bo));
    }

    /**
     * 删除用户角色定义
     *
     * @param ids 主键串
     */
    @SaCheckPermission("pj:projectCertificate:remove")
    @Log(title = "用户角色定义", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(pjProjectCertificateService.deleteWithValidByIds(List.of(ids), true));
    }
}
