package org.dromara.demo.controller;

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
import org.dromara.demo.domain.vo.OaMeetingVo;
import org.dromara.demo.domain.bo.OaMeetingBo;
import org.dromara.demo.service.IOaMeetingService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 会议预约
 *
 * @author Lion Li
 * @date 2026-04-14
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/demo/meeting")
public class OaMeetingController extends BaseController {

    private final IOaMeetingService oaMeetingService;

    /**
     * 查询会议预约列表
     */
    @SaCheckPermission("demo:meeting:list")
    @GetMapping("/list")
    public TableDataInfo<OaMeetingVo> list(OaMeetingBo bo, PageQuery pageQuery) {
        return oaMeetingService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出会议预约列表
     */
    @SaCheckPermission("demo:meeting:export")
    @Log(title = "会议预约", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(OaMeetingBo bo, HttpServletResponse response) {
        List<OaMeetingVo> list = oaMeetingService.queryList(bo);
        ExcelUtil.exportExcel(list, "会议预约", OaMeetingVo.class, response);
    }

    /**
     * 获取会议预约详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("demo:meeting:query")
    @GetMapping("/{id}")
    public R<OaMeetingVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(oaMeetingService.queryById(id));
    }

    /**
     * 新增会议预约
     */
    @SaCheckPermission("demo:meeting:add")
    @Log(title = "会议预约", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody OaMeetingBo bo) {
        return toAjax(oaMeetingService.insertByBo(bo));
    }

    /**
     * 修改会议预约
     */
    @SaCheckPermission("demo:meeting:edit")
    @Log(title = "会议预约", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody OaMeetingBo bo) {
        return toAjax(oaMeetingService.updateByBo(bo));
    }

    /**
     * 删除会议预约
     *
     * @param ids 主键串
     */
    @SaCheckPermission("demo:meeting:remove")
    @Log(title = "会议预约", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(oaMeetingService.deleteWithValidByIds(List.of(ids), true));
    }
}
