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
import org.dromara.app.pj.domain.vo.PjTaskUserVo;
import org.dromara.app.pj.domain.bo.PjTaskUserBo;
import org.dromara.app.pj.service.IPjTaskUserService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 任务角色
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/pj/taskUser")
public class PjTaskUserController extends BaseController {

    private final IPjTaskUserService pjTaskUserService;

    /**
     * 查询任务角色列表
     */
    @SaCheckPermission("pj:taskUser:list")
    @GetMapping("/list")
    public TableDataInfo<PjTaskUserVo> list(PjTaskUserBo bo, PageQuery pageQuery) {
        return pjTaskUserService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出任务角色列表
     */
    @SaCheckPermission("pj:taskUser:export")
    @Log(title = "任务角色", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(PjTaskUserBo bo, HttpServletResponse response) {
        List<PjTaskUserVo> list = pjTaskUserService.queryList(bo);
        ExcelUtil.exportExcel(list, "任务角色", PjTaskUserVo.class, response);
    }

    /**
     * 获取任务角色详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("pj:taskUser:query")
    @GetMapping("/{id}")
    public R<PjTaskUserVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(pjTaskUserService.queryById(id));
    }

    /**
     * 新增任务角色
     */
    @SaCheckPermission("pj:taskUser:add")
    @Log(title = "任务角色", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody PjTaskUserBo bo) {
        return toAjax(pjTaskUserService.insertByBo(bo));
    }

    /**
     * 修改任务角色
     */
    @SaCheckPermission("pj:taskUser:edit")
    @Log(title = "任务角色", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PjTaskUserBo bo) {
        return toAjax(pjTaskUserService.updateByBo(bo));
    }

    /**
     * 删除任务角色
     *
     * @param ids 主键串
     */
    @SaCheckPermission("pj:taskUser:remove")
    @Log(title = "任务角色", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(pjTaskUserService.deleteWithValidByIds(List.of(ids), true));
    }
}
