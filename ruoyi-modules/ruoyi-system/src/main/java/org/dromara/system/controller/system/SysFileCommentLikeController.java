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
import org.dromara.system.domain.vo.SysFileCommentLikeVo;
import org.dromara.system.domain.bo.SysFileCommentLikeBo;
import org.dromara.system.service.ISysFileCommentLikeService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 文件评论点赞
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/system/fileCommentLike")
public class SysFileCommentLikeController extends BaseController {

    private final ISysFileCommentLikeService sysFileCommentLikeService;

    /**
     * 查询文件评论点赞列表
     */
    @SaCheckPermission("system:fileCommentLike:list")
    @GetMapping("/list")
    public TableDataInfo<SysFileCommentLikeVo> list(SysFileCommentLikeBo bo, PageQuery pageQuery) {
        return sysFileCommentLikeService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出文件评论点赞列表
     */
    @SaCheckPermission("system:fileCommentLike:export")
    @Log(title = "文件评论点赞", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(SysFileCommentLikeBo bo, HttpServletResponse response) {
        List<SysFileCommentLikeVo> list = sysFileCommentLikeService.queryList(bo);
        ExcelUtil.exportExcel(list, "文件评论点赞", SysFileCommentLikeVo.class, response);
    }

    /**
     * 获取文件评论点赞详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("system:fileCommentLike:query")
    @GetMapping("/{id}")
    public R<SysFileCommentLikeVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(sysFileCommentLikeService.queryById(id));
    }

    /**
     * 新增文件评论点赞
     */
    @SaCheckPermission("system:fileCommentLike:add")
    @Log(title = "文件评论点赞", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody SysFileCommentLikeBo bo) {
        return toAjax(sysFileCommentLikeService.insertByBo(bo));
    }

    /**
     * 修改文件评论点赞
     */
    @SaCheckPermission("system:fileCommentLike:edit")
    @Log(title = "文件评论点赞", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody SysFileCommentLikeBo bo) {
        return toAjax(sysFileCommentLikeService.updateByBo(bo));
    }

    /**
     * 删除文件评论点赞
     *
     * @param ids 主键串
     */
    @SaCheckPermission("system:fileCommentLike:remove")
    @Log(title = "文件评论点赞", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(sysFileCommentLikeService.deleteWithValidByIds(List.of(ids), true));
    }
}
