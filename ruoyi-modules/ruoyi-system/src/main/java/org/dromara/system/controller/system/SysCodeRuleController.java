package org.dromara.system.controller.system;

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
import org.dromara.system.domain.vo.SysCodeRuleVo;
import org.dromara.system.domain.bo.SysCodeRuleBo;
import org.dromara.system.service.ISysCodeRuleService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 编码规则主
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/system/codeRule")
public class SysCodeRuleController extends BaseController {

    private final ISysCodeRuleService sysCodeRuleService;

    /**
     * 查询编码规则主列表
     */
    @SaCheckPermission("system:codeRule:list")
    @GetMapping("/list")
    public TableDataInfo<SysCodeRuleVo> list(SysCodeRuleBo bo, PageQuery pageQuery) {
        return sysCodeRuleService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出编码规则主列表
     */
    @SaCheckPermission("system:codeRule:export")
    @Log(title = "编码规则主", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(SysCodeRuleBo bo, HttpServletResponse response) {
        List<SysCodeRuleVo> list = sysCodeRuleService.queryList(bo);
        ExcelUtil.exportExcel(list, "编码规则主", SysCodeRuleVo.class, response);
    }

    /**
     * 获取编码规则主详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("system:codeRule:query")
    @GetMapping("/{id}")
    public R<SysCodeRuleVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(sysCodeRuleService.queryById(id));
    }

    /**
     * 新增编码规则主
     */
    @SaCheckPermission("system:codeRule:add")
    @Log(title = "编码规则主", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody SysCodeRuleBo bo) {
        return toAjax(sysCodeRuleService.insertByBo(bo));
    }

    /**
     * 修改编码规则主
     */
    @SaCheckPermission("system:codeRule:edit")
    @Log(title = "编码规则主", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody SysCodeRuleBo bo) {
        return toAjax(sysCodeRuleService.updateByBo(bo));
    }

    /**
     * 删除编码规则主
     *
     * @param ids 主键串
     */
    @SaCheckPermission("system:codeRule:remove")
    @Log(title = "编码规则主", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(sysCodeRuleService.deleteWithValidByIds(List.of(ids), true));
    }
}
