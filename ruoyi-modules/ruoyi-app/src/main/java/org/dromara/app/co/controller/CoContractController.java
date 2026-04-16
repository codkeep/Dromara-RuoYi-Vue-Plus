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
import org.dromara.app.co.domain.vo.CoContractStatsVo;
import org.dromara.app.co.domain.vo.CoContractVo;
import org.dromara.app.co.domain.bo.CoContractBo;
import org.dromara.app.co.service.ICoContractService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 公司合同
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/co/contract")
public class CoContractController extends BaseController {

    private final ICoContractService coContractService;

    /**
     * 查询公司合同列表
     */
    @SaCheckPermission("co:contract:list")
    @GetMapping("/list")
    public TableDataInfo<CoContractVo> list(CoContractBo bo, PageQuery pageQuery) {
        return coContractService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询合同统计信息
     */
    @SaCheckPermission("co:contract:list")
    @GetMapping("/stats")
    public R<CoContractStatsVo> stats(CoContractBo bo) {
        return R.ok(coContractService.queryStats(bo));
    }

    /**
     * 导出公司合同列表
     */
    @SaCheckPermission("co:contract:export")
    @Log(title = "公司合同", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(CoContractBo bo, HttpServletResponse response) {
        List<CoContractVo> list = coContractService.queryList(bo);
        ExcelUtil.exportExcel(list, "公司合同", CoContractVo.class, response);
    }

    /**
     * 获取公司合同详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("co:contract:query")
    @GetMapping("/{id}")
    public R<CoContractVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(coContractService.queryById(id));
    }

    /**
     * 新增公司合同
     */
    @SaCheckPermission("co:contract:add")
    @Log(title = "公司合同", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody CoContractBo bo) {
        return toAjax(coContractService.insertByBo(bo));
    }

    /**
     * 修改公司合同
     */
    @SaCheckPermission("co:contract:edit")
    @Log(title = "公司合同", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody CoContractBo bo) {
        return toAjax(coContractService.updateByBo(bo));
    }

    /**
     * 删除公司合同
     *
     * @param ids 主键串
     */
    @SaCheckPermission("co:contract:remove")
    @Log(title = "公司合同", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(coContractService.deleteWithValidByIds(List.of(ids), true));
    }
}
