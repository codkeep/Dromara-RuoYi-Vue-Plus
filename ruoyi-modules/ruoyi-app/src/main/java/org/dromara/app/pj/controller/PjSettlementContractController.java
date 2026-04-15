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
import org.dromara.app.pj.domain.vo.PjSettlementContractVo;
import org.dromara.app.pj.domain.bo.PjSettlementContractBo;
import org.dromara.app.pj.service.IPjSettlementContractService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 结算关联合同
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/pj/settlementContract")
public class PjSettlementContractController extends BaseController {

    private final IPjSettlementContractService pjSettlementContractService;

    /**
     * 查询结算关联合同列表
     */
    @SaCheckPermission("pj:settlementContract:list")
    @GetMapping("/list")
    public TableDataInfo<PjSettlementContractVo> list(PjSettlementContractBo bo, PageQuery pageQuery) {
        return pjSettlementContractService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出结算关联合同列表
     */
    @SaCheckPermission("pj:settlementContract:export")
    @Log(title = "结算关联合同", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(PjSettlementContractBo bo, HttpServletResponse response) {
        List<PjSettlementContractVo> list = pjSettlementContractService.queryList(bo);
        ExcelUtil.exportExcel(list, "结算关联合同", PjSettlementContractVo.class, response);
    }

    /**
     * 获取结算关联合同详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("pj:settlementContract:query")
    @GetMapping("/{id}")
    public R<PjSettlementContractVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(pjSettlementContractService.queryById(id));
    }

    /**
     * 新增结算关联合同
     */
    @SaCheckPermission("pj:settlementContract:add")
    @Log(title = "结算关联合同", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody PjSettlementContractBo bo) {
        return toAjax(pjSettlementContractService.insertByBo(bo));
    }

    /**
     * 修改结算关联合同
     */
    @SaCheckPermission("pj:settlementContract:edit")
    @Log(title = "结算关联合同", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PjSettlementContractBo bo) {
        return toAjax(pjSettlementContractService.updateByBo(bo));
    }

    /**
     * 删除结算关联合同
     *
     * @param ids 主键串
     */
    @SaCheckPermission("pj:settlementContract:remove")
    @Log(title = "结算关联合同", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(pjSettlementContractService.deleteWithValidByIds(List.of(ids), true));
    }
}
