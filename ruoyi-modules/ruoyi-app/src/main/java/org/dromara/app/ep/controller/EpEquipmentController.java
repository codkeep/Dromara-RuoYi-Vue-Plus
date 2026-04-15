package org.dromara.app.ep.controller;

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
import org.dromara.app.ep.domain.vo.EpEquipmentVo;
import org.dromara.app.ep.domain.bo.EpEquipmentBo;
import org.dromara.app.ep.service.IEpEquipmentService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 资产主
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/ep/equipment")
public class EpEquipmentController extends BaseController {

    private final IEpEquipmentService epEquipmentService;

    /**
     * 查询资产主列表
     */
    @SaCheckPermission("ep:equipment:list")
    @GetMapping("/list")
    public TableDataInfo<EpEquipmentVo> list(EpEquipmentBo bo, PageQuery pageQuery) {
        return epEquipmentService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出资产主列表
     */
    @SaCheckPermission("ep:equipment:export")
    @Log(title = "资产主", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(EpEquipmentBo bo, HttpServletResponse response) {
        List<EpEquipmentVo> list = epEquipmentService.queryList(bo);
        ExcelUtil.exportExcel(list, "资产主", EpEquipmentVo.class, response);
    }

    /**
     * 获取资产主详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("ep:equipment:query")
    @GetMapping("/{id}")
    public R<EpEquipmentVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(epEquipmentService.queryById(id));
    }

    /**
     * 新增资产主
     */
    @SaCheckPermission("ep:equipment:add")
    @Log(title = "资产主", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody EpEquipmentBo bo) {
        return toAjax(epEquipmentService.insertByBo(bo));
    }

    /**
     * 修改资产主
     */
    @SaCheckPermission("ep:equipment:edit")
    @Log(title = "资产主", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody EpEquipmentBo bo) {
        return toAjax(epEquipmentService.updateByBo(bo));
    }

    /**
     * 删除资产主
     *
     * @param ids 主键串
     */
    @SaCheckPermission("ep:equipment:remove")
    @Log(title = "资产主", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(epEquipmentService.deleteWithValidByIds(List.of(ids), true));
    }
}
