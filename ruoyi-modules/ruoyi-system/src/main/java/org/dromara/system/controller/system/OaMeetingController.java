package org.dromara.system.controller.system;

import cn.dev33.satoken.annotation.SaCheckPermission;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.idempotent.annotation.RepeatSubmit;
import org.dromara.common.log.annotation.Log;
import org.dromara.common.log.enums.BusinessType;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.web.core.BaseController;
import org.dromara.system.domain.bo.OaMeetingBo;
import org.dromara.system.domain.vo.OaMeetingVo;
import org.dromara.system.service.IOaMeetingService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 会议管理控制器
 */
@Validated
@RestController
@RequiredArgsConstructor
@RequestMapping("/system/meeting")
public class OaMeetingController extends BaseController {

    private final IOaMeetingService oaMeetingService;

    /**
     * 查询会议列表
     */
    @SaCheckPermission("system:meeting:list")
    @GetMapping("/list")
    public TableDataInfo<OaMeetingVo> list(OaMeetingBo bo, PageQuery pageQuery) {
        return oaMeetingService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询会议详情
     */
    @SaCheckPermission("system:meeting:query")
    @GetMapping("/{id}")
    public R<OaMeetingVo> getInfo(@NotNull(message = "会议ID不能为空") @PathVariable Long id) {
        return R.ok(oaMeetingService.queryById(id));
    }

    /**
     * 新增会议
     */
    @SaCheckPermission("system:meeting:add")
    @Log(title = "会议管理", businessType = BusinessType.INSERT)
    @RepeatSubmit
    @PostMapping
    public R<Long> add(@Validated(AddGroup.class) @RequestBody OaMeetingBo bo) {
        return R.ok(oaMeetingService.insertByBo(bo));
    }

    /**
     * 修改会议
     */
    @SaCheckPermission("system:meeting:edit")
    @Log(title = "会议管理", businessType = BusinessType.UPDATE)
    @RepeatSubmit
    @PutMapping
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody OaMeetingBo bo) {
        return toAjax(oaMeetingService.updateByBo(bo));
    }

    /**
     * 删除会议
     */
    @SaCheckPermission("system:meeting:remove")
    @Log(title = "会议管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "会议ID不能为空") @PathVariable Long[] ids) {
        return toAjax(oaMeetingService.deleteWithValidByIds(List.of(ids)));
    }

}
