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
import org.dromara.app.pj.domain.vo.PjFolderVo;
import org.dromara.app.pj.domain.bo.PjFolderBo;
import org.dromara.app.pj.service.IPjFolderService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 模板文件夹
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/pj/folder")
public class PjFolderController extends BaseController {

    private final IPjFolderService pjFolderService;

    /**
     * 查询模板文件夹列表
     */
    @SaCheckPermission("pj:folder:list")
    @GetMapping("/list")
    public TableDataInfo<PjFolderVo> list(PjFolderBo bo, PageQuery pageQuery) {
        return pjFolderService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出模板文件夹列表
     */
    @SaCheckPermission("pj:folder:export")
    @Log(title = "模板文件夹", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(PjFolderBo bo, HttpServletResponse response) {
        List<PjFolderVo> list = pjFolderService.queryList(bo);
        ExcelUtil.exportExcel(list, "模板文件夹", PjFolderVo.class, response);
    }

    /**
     * 获取模板文件夹详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("pj:folder:query")
    @GetMapping("/{id}")
    public R<PjFolderVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(pjFolderService.queryById(id));
    }

    /**
     * 新增模板文件夹
     */
    @SaCheckPermission("pj:folder:add")
    @Log(title = "模板文件夹", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody PjFolderBo bo) {
        return toAjax(pjFolderService.insertByBo(bo));
    }

    /**
     * 修改模板文件夹
     */
    @SaCheckPermission("pj:folder:edit")
    @Log(title = "模板文件夹", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PjFolderBo bo) {
        return toAjax(pjFolderService.updateByBo(bo));
    }

    /**
     * 删除模板文件夹
     *
     * @param ids 主键串
     */
    @SaCheckPermission("pj:folder:remove")
    @Log(title = "模板文件夹", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(pjFolderService.deleteWithValidByIds(List.of(ids), true));
    }
}
