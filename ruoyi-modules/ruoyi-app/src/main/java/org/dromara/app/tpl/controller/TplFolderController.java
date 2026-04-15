package org.dromara.app.tpl.controller;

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
import org.dromara.app.tpl.domain.vo.TplFolderVo;
import org.dromara.app.tpl.domain.bo.TplFolderBo;
import org.dromara.app.tpl.service.ITplFolderService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 模板文件夹
 *
 * @author Lion Li
 * @date 2026-04-14
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/tpl/folder")
public class TplFolderController extends BaseController {

    private final ITplFolderService tplFolderService;

    /**
     * 查询模板文件夹列表
     */
    @SaCheckPermission("tpl:folder:list")
    @GetMapping("/list")
    public TableDataInfo<TplFolderVo> list(TplFolderBo bo, PageQuery pageQuery) {
        return tplFolderService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出模板文件夹列表
     */
    @SaCheckPermission("tpl:folder:export")
    @Log(title = "模板文件夹", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(TplFolderBo bo, HttpServletResponse response) {
        List<TplFolderVo> list = tplFolderService.queryList(bo);
        ExcelUtil.exportExcel(list, "模板文件夹", TplFolderVo.class, response);
    }

    /**
     * 获取模板文件夹详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("tpl:folder:query")
    @GetMapping("/{id}")
    public R<TplFolderVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(tplFolderService.queryById(id));
    }

    /**
     * 新增模板文件夹
     */
    @SaCheckPermission("tpl:folder:add")
    @Log(title = "模板文件夹", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody TplFolderBo bo) {
        return toAjax(tplFolderService.insertByBo(bo));
    }

    /**
     * 修改模板文件夹
     */
    @SaCheckPermission("tpl:folder:edit")
    @Log(title = "模板文件夹", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody TplFolderBo bo) {
        return toAjax(tplFolderService.updateByBo(bo));
    }

    /**
     * 删除模板文件夹
     *
     * @param ids 主键串
     */
    @SaCheckPermission("tpl:folder:remove")
    @Log(title = "模板文件夹", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(tplFolderService.deleteWithValidByIds(List.of(ids), true));
    }
}
