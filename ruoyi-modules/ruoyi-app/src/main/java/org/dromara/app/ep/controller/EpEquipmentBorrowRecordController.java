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
import org.dromara.app.ep.domain.vo.EpEquipmentBorrowRecordVo;
import org.dromara.app.ep.domain.bo.EpEquipmentBorrowRecordBo;
import org.dromara.app.ep.service.IEpEquipmentBorrowRecordService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 资产借用归还记录
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/ep/equipmentBorrowRecord")
public class EpEquipmentBorrowRecordController extends BaseController {

    private final IEpEquipmentBorrowRecordService epEquipmentBorrowRecordService;

    /**
     * 查询资产借用归还记录列表
     */
    @SaCheckPermission("ep:equipmentBorrowRecord:list")
    @GetMapping("/list")
    public TableDataInfo<EpEquipmentBorrowRecordVo> list(EpEquipmentBorrowRecordBo bo, PageQuery pageQuery) {
        return epEquipmentBorrowRecordService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出资产借用归还记录列表
     */
    @SaCheckPermission("ep:equipmentBorrowRecord:export")
    @Log(title = "资产借用归还记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(EpEquipmentBorrowRecordBo bo, HttpServletResponse response) {
        List<EpEquipmentBorrowRecordVo> list = epEquipmentBorrowRecordService.queryList(bo);
        ExcelUtil.exportExcel(list, "资产借用归还记录", EpEquipmentBorrowRecordVo.class, response);
    }

    /**
     * 获取资产借用归还记录详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("ep:equipmentBorrowRecord:query")
    @GetMapping("/{id}")
    public R<EpEquipmentBorrowRecordVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(epEquipmentBorrowRecordService.queryById(id));
    }

    /**
     * 新增资产借用归还记录
     */
    @SaCheckPermission("ep:equipmentBorrowRecord:add")
    @Log(title = "资产借用归还记录", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody EpEquipmentBorrowRecordBo bo) {
        return toAjax(epEquipmentBorrowRecordService.insertByBo(bo));
    }

    /**
     * 修改资产借用归还记录
     */
    @SaCheckPermission("ep:equipmentBorrowRecord:edit")
    @Log(title = "资产借用归还记录", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody EpEquipmentBorrowRecordBo bo) {
        return toAjax(epEquipmentBorrowRecordService.updateByBo(bo));
    }

    /**
     * 删除资产借用归还记录
     *
     * @param ids 主键串
     */
    @SaCheckPermission("ep:equipmentBorrowRecord:remove")
    @Log(title = "资产借用归还记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(epEquipmentBorrowRecordService.deleteWithValidByIds(List.of(ids), true));
    }
}
