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
import org.dromara.app.oa.domain.vo.OaDocumentReaderVo;
import org.dromara.app.oa.domain.bo.OaDocumentReaderBo;
import org.dromara.app.oa.service.IOaDocumentReaderService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 公文可阅读人员
 *
 * @author Lion Li
 * @date 2026-04-17
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/oa/documentReader")
public class OaDocumentReaderController extends BaseController {

    private final IOaDocumentReaderService oaDocumentReaderService;

    /**
     * 查询公文可阅读人员列表
     */
    @SaCheckPermission("oa:documentReader:list")
    @GetMapping("/list")
    public TableDataInfo<OaDocumentReaderVo> list(OaDocumentReaderBo bo, PageQuery pageQuery) {
        return oaDocumentReaderService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出公文可阅读人员列表
     */
    @SaCheckPermission("oa:documentReader:export")
    @Log(title = "公文可阅读人员", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(OaDocumentReaderBo bo, HttpServletResponse response) {
        List<OaDocumentReaderVo> list = oaDocumentReaderService.queryList(bo);
        ExcelUtil.exportExcel(list, "公文可阅读人员", OaDocumentReaderVo.class, response);
    }

    /**
     * 获取公文可阅读人员详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("oa:documentReader:query")
    @GetMapping("/{id}")
    public R<OaDocumentReaderVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(oaDocumentReaderService.queryById(id));
    }

    /**
     * 新增公文可阅读人员
     */
    @SaCheckPermission("oa:documentReader:add")
    @Log(title = "公文可阅读人员", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody OaDocumentReaderBo bo) {
        return toAjax(oaDocumentReaderService.insertByBo(bo));
    }

    /**
     * 修改公文可阅读人员
     */
    @SaCheckPermission("oa:documentReader:edit")
    @Log(title = "公文可阅读人员", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody OaDocumentReaderBo bo) {
        return toAjax(oaDocumentReaderService.updateByBo(bo));
    }

    /**
     * 删除公文可阅读人员
     *
     * @param ids 主键串
     */
    @SaCheckPermission("oa:documentReader:remove")
    @Log(title = "公文可阅读人员", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(oaDocumentReaderService.deleteWithValidByIds(List.of(ids), true));
    }
}
