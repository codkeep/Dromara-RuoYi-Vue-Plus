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
import org.dromara.app.co.domain.vo.CoContractPaymentRecordVo;
import org.dromara.app.co.domain.bo.CoContractPaymentRecordBo;
import org.dromara.app.co.service.ICoContractPaymentRecordService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 合同收付款记录
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/co/contractPaymentRecord")
public class CoContractPaymentRecordController extends BaseController {

    private final ICoContractPaymentRecordService coContractPaymentRecordService;

    /**
     * 查询合同收付款记录列表
     */
    @SaCheckPermission("co:contractPaymentRecord:list")
    @GetMapping("/list")
    public TableDataInfo<CoContractPaymentRecordVo> list(CoContractPaymentRecordBo bo, PageQuery pageQuery) {
        return coContractPaymentRecordService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出合同收付款记录列表
     */
    @SaCheckPermission("co:contractPaymentRecord:export")
    @Log(title = "合同收付款记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(CoContractPaymentRecordBo bo, HttpServletResponse response) {
        List<CoContractPaymentRecordVo> list = coContractPaymentRecordService.queryList(bo);
        ExcelUtil.exportExcel(list, "合同收付款记录", CoContractPaymentRecordVo.class, response);
    }

    /**
     * 获取合同收付款记录详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("co:contractPaymentRecord:query")
    @GetMapping("/{id}")
    public R<CoContractPaymentRecordVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(coContractPaymentRecordService.queryById(id));
    }

    /**
     * 新增合同收付款记录
     */
    @SaCheckPermission("co:contractPaymentRecord:add")
    @Log(title = "合同收付款记录", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody CoContractPaymentRecordBo bo) {
        return toAjax(coContractPaymentRecordService.insertByBo(bo));
    }

    /**
     * 修改合同收付款记录
     */
    @SaCheckPermission("co:contractPaymentRecord:edit")
    @Log(title = "合同收付款记录", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody CoContractPaymentRecordBo bo) {
        return toAjax(coContractPaymentRecordService.updateByBo(bo));
    }

    /**
     * 删除合同收付款记录
     *
     * @param ids 主键串
     */
    @SaCheckPermission("co:contractPaymentRecord:remove")
    @Log(title = "合同收付款记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(coContractPaymentRecordService.deleteWithValidByIds(List.of(ids), true));
    }
}
