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
import org.dromara.app.co.domain.vo.CoTenderSupplierVo;
import org.dromara.app.co.domain.bo.CoTenderSupplierBo;
import org.dromara.app.co.service.ICoTenderSupplierService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 招标供应商
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/co/tenderSupplier")
public class CoTenderSupplierController extends BaseController {

    private final ICoTenderSupplierService coTenderSupplierService;

    /**
     * 查询招标供应商列表
     */
    @SaCheckPermission("co:tenderSupplier:list")
    @GetMapping("/list")
    public TableDataInfo<CoTenderSupplierVo> list(CoTenderSupplierBo bo, PageQuery pageQuery) {
        return coTenderSupplierService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出招标供应商列表
     */
    @SaCheckPermission("co:tenderSupplier:export")
    @Log(title = "招标供应商", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(CoTenderSupplierBo bo, HttpServletResponse response) {
        List<CoTenderSupplierVo> list = coTenderSupplierService.queryList(bo);
        ExcelUtil.exportExcel(list, "招标供应商", CoTenderSupplierVo.class, response);
    }

    /**
     * 获取招标供应商详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("co:tenderSupplier:query")
    @GetMapping("/{id}")
    public R<CoTenderSupplierVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(coTenderSupplierService.queryById(id));
    }

    /**
     * 新增招标供应商
     */
    @SaCheckPermission("co:tenderSupplier:add")
    @Log(title = "招标供应商", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody CoTenderSupplierBo bo) {
        return toAjax(coTenderSupplierService.insertByBo(bo));
    }

    /**
     * 修改招标供应商
     */
    @SaCheckPermission("co:tenderSupplier:edit")
    @Log(title = "招标供应商", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody CoTenderSupplierBo bo) {
        return toAjax(coTenderSupplierService.updateByBo(bo));
    }

    /**
     * 删除招标供应商
     *
     * @param ids 主键串
     */
    @SaCheckPermission("co:tenderSupplier:remove")
    @Log(title = "招标供应商", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(coTenderSupplierService.deleteWithValidByIds(List.of(ids), true));
    }
}
