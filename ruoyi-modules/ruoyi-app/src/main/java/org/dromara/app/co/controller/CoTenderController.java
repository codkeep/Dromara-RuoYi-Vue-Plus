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
import org.dromara.app.co.domain.vo.CoTenderVo;
import org.dromara.app.co.domain.bo.CoTenderBo;
import org.dromara.app.co.service.ICoTenderService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 招标主
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/co/tender")
public class CoTenderController extends BaseController {

    private final ICoTenderService coTenderService;

    /**
     * 查询招标主列表
     */
    @SaCheckPermission("co:tender:list")
    @GetMapping("/list")
    public TableDataInfo<CoTenderVo> list(CoTenderBo bo, PageQuery pageQuery) {
        return coTenderService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出招标主列表
     */
    @SaCheckPermission("co:tender:export")
    @Log(title = "招标主", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(CoTenderBo bo, HttpServletResponse response) {
        List<CoTenderVo> list = coTenderService.queryList(bo);
        ExcelUtil.exportExcel(list, "招标主", CoTenderVo.class, response);
    }

    /**
     * 获取招标主详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("co:tender:query")
    @GetMapping("/{id}")
    public R<CoTenderVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(coTenderService.queryById(id));
    }

    /**
     * 新增招标主
     */
    @SaCheckPermission("co:tender:add")
    @Log(title = "招标主", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody CoTenderBo bo) {
        return toAjax(coTenderService.insertByBo(bo));
    }

    /**
     * 修改招标主
     */
    @SaCheckPermission("co:tender:edit")
    @Log(title = "招标主", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody CoTenderBo bo) {
        return toAjax(coTenderService.updateByBo(bo));
    }

    /**
     * 删除招标主
     *
     * @param ids 主键串
     */
    @SaCheckPermission("co:tender:remove")
    @Log(title = "招标主", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(coTenderService.deleteWithValidByIds(List.of(ids), true));
    }
}
