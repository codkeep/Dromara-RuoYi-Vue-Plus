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
import org.dromara.app.co.domain.vo.CoBidSummaryVo;
import org.dromara.app.co.domain.vo.CoBidVo;
import org.dromara.app.co.domain.bo.CoBidBo;
import org.dromara.app.co.service.ICoBidService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 投标主
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/co/bid")
public class CoBidController extends BaseController {

    private final ICoBidService coBidService;

    /**
     * 查询投标主列表
     */
    @SaCheckPermission("co:bid:list")
    @GetMapping("/list")
    public TableDataInfo<CoBidVo> list(CoBidBo bo, PageQuery pageQuery) {
        return coBidService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询投标管理统计
     */
    @SaCheckPermission("co:bid:list")
    @GetMapping("/summary")
    public R<CoBidSummaryVo> summary(CoBidBo bo) {
        return R.ok(coBidService.querySummary(bo));
    }

    /**
     * 导出投标主列表
     */
    @SaCheckPermission("co:bid:export")
    @Log(title = "投标主", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(CoBidBo bo, HttpServletResponse response) {
        List<CoBidVo> list = coBidService.queryList(bo);
        ExcelUtil.exportExcel(list, "投标主", CoBidVo.class, response);
    }

    /**
     * 获取投标主详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("co:bid:query")
    @GetMapping("/{id}")
    public R<CoBidVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(coBidService.queryById(id));
    }

    /**
     * 新增投标主
     */
    @SaCheckPermission("co:bid:add")
    @Log(title = "投标主", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody CoBidBo bo) {
        return toAjax(coBidService.insertByBo(bo));
    }

    /**
     * 修改投标主
     */
    @SaCheckPermission("co:bid:edit")
    @Log(title = "投标主", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody CoBidBo bo) {
        return toAjax(coBidService.updateByBo(bo));
    }

    /**
     * 删除投标主
     *
     * @param ids 主键串
     */
    @SaCheckPermission("co:bid:remove")
    @Log(title = "投标主", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(coBidService.deleteWithValidByIds(List.of(ids), true));
    }
}
