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
import org.dromara.app.pj.domain.vo.PjPostVo;
import org.dromara.app.pj.domain.bo.PjPostBo;
import org.dromara.app.pj.service.IPjPostService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 模板岗位
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/pj/post")
public class PjPostController extends BaseController {

    private final IPjPostService pjPostService;

    /**
     * 查询模板岗位列表
     */
    @SaCheckPermission("pj:post:list")
    @GetMapping("/list")
    public TableDataInfo<PjPostVo> list(PjPostBo bo, PageQuery pageQuery) {
        return pjPostService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出模板岗位列表
     */
    @SaCheckPermission("pj:post:export")
    @Log(title = "模板岗位", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(PjPostBo bo, HttpServletResponse response) {
        List<PjPostVo> list = pjPostService.queryList(bo);
        ExcelUtil.exportExcel(list, "模板岗位", PjPostVo.class, response);
    }

    /**
     * 获取模板岗位详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("pj:post:query")
    @GetMapping("/{id}")
    public R<PjPostVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(pjPostService.queryById(id));
    }

    /**
     * 新增模板岗位
     */
    @SaCheckPermission("pj:post:add")
    @Log(title = "模板岗位", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody PjPostBo bo) {
        return toAjax(pjPostService.insertByBo(bo));
    }

    /**
     * 修改模板岗位
     */
    @SaCheckPermission("pj:post:edit")
    @Log(title = "模板岗位", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PjPostBo bo) {
        return toAjax(pjPostService.updateByBo(bo));
    }

    /**
     * 删除模板岗位
     *
     * @param ids 主键串
     */
    @SaCheckPermission("pj:post:remove")
    @Log(title = "模板岗位", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(pjPostService.deleteWithValidByIds(List.of(ids), true));
    }
}
