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
import org.dromara.system.domain.vo.SysFileZipVo;
import org.dromara.system.domain.bo.SysFileZipBo;
import org.dromara.system.service.ISysFileZipService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 打包历史
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/system/fileZip")
public class SysFileZipController extends BaseController {

    private final ISysFileZipService sysFileZipService;

    /**
     * 查询打包历史列表
     */
    @SaCheckPermission("system:fileZip:list")
    @GetMapping("/list")
    public TableDataInfo<SysFileZipVo> list(SysFileZipBo bo, PageQuery pageQuery) {
        return sysFileZipService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出打包历史列表
     */
    @SaCheckPermission("system:fileZip:export")
    @Log(title = "打包历史", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(SysFileZipBo bo, HttpServletResponse response) {
        List<SysFileZipVo> list = sysFileZipService.queryList(bo);
        ExcelUtil.exportExcel(list, "打包历史", SysFileZipVo.class, response);
    }

    /**
     * 获取打包历史详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("system:fileZip:query")
    @GetMapping("/{id}")
    public R<SysFileZipVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(sysFileZipService.queryById(id));
    }

    /**
     * 新增打包历史
     */
    @SaCheckPermission("system:fileZip:add")
    @Log(title = "打包历史", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody SysFileZipBo bo) {
        return toAjax(sysFileZipService.insertByBo(bo));
    }

    /**
     * 修改打包历史
     */
    @SaCheckPermission("system:fileZip:edit")
    @Log(title = "打包历史", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody SysFileZipBo bo) {
        return toAjax(sysFileZipService.updateByBo(bo));
    }

    /**
     * 删除打包历史
     *
     * @param ids 主键串
     */
    @SaCheckPermission("system:fileZip:remove")
    @Log(title = "打包历史", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(sysFileZipService.deleteWithValidByIds(List.of(ids), true));
    }
}
