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
import org.dromara.system.domain.vo.SysFileCommentVo;
import org.dromara.system.domain.bo.SysFileCommentBo;
import org.dromara.system.service.ISysFileCommentService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 文件评论
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/system/fileComment")
public class SysFileCommentController extends BaseController {

    private final ISysFileCommentService sysFileCommentService;

    /**
     * 查询文件评论列表
     */
    @SaCheckPermission("system:fileComment:list")
    @GetMapping("/list")
    public TableDataInfo<SysFileCommentVo> list(SysFileCommentBo bo, PageQuery pageQuery) {
        return sysFileCommentService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出文件评论列表
     */
    @SaCheckPermission("system:fileComment:export")
    @Log(title = "文件评论", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(SysFileCommentBo bo, HttpServletResponse response) {
        List<SysFileCommentVo> list = sysFileCommentService.queryList(bo);
        ExcelUtil.exportExcel(list, "文件评论", SysFileCommentVo.class, response);
    }

    /**
     * 获取文件评论详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("system:fileComment:query")
    @GetMapping("/{id}")
    public R<SysFileCommentVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(sysFileCommentService.queryById(id));
    }

    /**
     * 新增文件评论
     */
    @SaCheckPermission("system:fileComment:add")
    @Log(title = "文件评论", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody SysFileCommentBo bo) {
        return toAjax(sysFileCommentService.insertByBo(bo));
    }

    /**
     * 修改文件评论
     */
    @SaCheckPermission("system:fileComment:edit")
    @Log(title = "文件评论", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody SysFileCommentBo bo) {
        return toAjax(sysFileCommentService.updateByBo(bo));
    }

    /**
     * 删除文件评论
     *
     * @param ids 主键串
     */
    @SaCheckPermission("system:fileComment:remove")
    @Log(title = "文件评论", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(sysFileCommentService.deleteWithValidByIds(List.of(ids), true));
    }
}
