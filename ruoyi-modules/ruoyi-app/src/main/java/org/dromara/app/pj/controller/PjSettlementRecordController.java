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
import org.dromara.app.pj.domain.vo.PjSettlementRecordVo;
import org.dromara.app.pj.domain.bo.PjSettlementRecordBo;
import org.dromara.app.pj.service.IPjSettlementRecordService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 项目结算记录
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/pj/settlementRecord")
public class PjSettlementRecordController extends BaseController {

    private final IPjSettlementRecordService pjSettlementRecordService;

    /**
     * 查询项目结算记录列表
     */
    @SaCheckPermission("pj:settlementRecord:list")
    @GetMapping("/list")
    public TableDataInfo<PjSettlementRecordVo> list(PjSettlementRecordBo bo, PageQuery pageQuery) {
        return pjSettlementRecordService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出项目结算记录列表
     */
    @SaCheckPermission("pj:settlementRecord:export")
    @Log(title = "项目结算记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(PjSettlementRecordBo bo, HttpServletResponse response) {
        List<PjSettlementRecordVo> list = pjSettlementRecordService.queryList(bo);
        ExcelUtil.exportExcel(list, "项目结算记录", PjSettlementRecordVo.class, response);
    }

    /**
     * 获取项目结算记录详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("pj:settlementRecord:query")
    @GetMapping("/{id}")
    public R<PjSettlementRecordVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(pjSettlementRecordService.queryById(id));
    }

    /**
     * 新增项目结算记录
     */
    @SaCheckPermission("pj:settlementRecord:add")
    @Log(title = "项目结算记录", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody PjSettlementRecordBo bo) {
        return toAjax(pjSettlementRecordService.insertByBo(bo));
    }

    /**
     * 修改项目结算记录
     */
    @SaCheckPermission("pj:settlementRecord:edit")
    @Log(title = "项目结算记录", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PjSettlementRecordBo bo) {
        return toAjax(pjSettlementRecordService.updateByBo(bo));
    }

    /**
     * 删除项目结算记录
     *
     * @param ids 主键串
     */
    @SaCheckPermission("pj:settlementRecord:remove")
    @Log(title = "项目结算记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(pjSettlementRecordService.deleteWithValidByIds(List.of(ids), true));
    }
}
