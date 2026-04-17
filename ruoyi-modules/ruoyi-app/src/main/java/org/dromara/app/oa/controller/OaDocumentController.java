package org.dromara.app.oa.controller;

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
import org.dromara.app.oa.domain.vo.OaDocumentVo;
import org.dromara.app.oa.domain.bo.OaDocumentBo;
import org.dromara.app.oa.service.IOaDocumentService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 公文主
 *
 * @author Lion Li
 * @date 2026-04-17
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/oa/document")
public class OaDocumentController extends BaseController {

    private final IOaDocumentService oaDocumentService;

    /**
     * 查询公文主列表
     */
    @SaCheckPermission("oa:document:list")
    @GetMapping("/list")
    public TableDataInfo<OaDocumentVo> list(OaDocumentBo bo, PageQuery pageQuery) {
        return oaDocumentService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出公文主列表
     */
    @SaCheckPermission("oa:document:export")
    @Log(title = "公文主", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(OaDocumentBo bo, HttpServletResponse response) {
        List<OaDocumentVo> list = oaDocumentService.queryList(bo);
        ExcelUtil.exportExcel(list, "公文主", OaDocumentVo.class, response);
    }

    /**
     * 获取公文主详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("oa:document:query")
    @GetMapping("/{id}")
    public R<OaDocumentVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(oaDocumentService.queryById(id));
    }

    /**
     * 新增公文主
     */
    @SaCheckPermission("oa:document:add")
    @Log(title = "公文主", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody OaDocumentBo bo) {
        return toAjax(oaDocumentService.insertByBo(bo));
    }

    /**
     * 修改公文主
     */
    @SaCheckPermission("oa:document:edit")
    @Log(title = "公文主", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody OaDocumentBo bo) {
        return toAjax(oaDocumentService.updateByBo(bo));
    }

    /**
     * 删除公文主
     *
     * @param ids 主键串
     */
    @SaCheckPermission("oa:document:remove")
    @Log(title = "公文主", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(oaDocumentService.deleteWithValidByIds(List.of(ids), true));
    }
}
