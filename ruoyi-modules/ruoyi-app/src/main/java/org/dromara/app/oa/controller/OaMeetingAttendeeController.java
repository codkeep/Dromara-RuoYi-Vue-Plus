package org.dromara.app.oa.controller;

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
import org.dromara.app.oa.domain.vo.OaMeetingAttendeeVo;
import org.dromara.app.oa.domain.bo.OaMeetingAttendeeBo;
import org.dromara.app.oa.service.IOaMeetingAttendeeService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 会议参会人员
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/oa/meetingAttendee")
public class OaMeetingAttendeeController extends BaseController {

    private final IOaMeetingAttendeeService oaMeetingAttendeeService;

    /**
     * 查询会议参会人员列表
     */
    @SaCheckPermission("oa:meetingAttendee:list")
    @GetMapping("/list")
    public TableDataInfo<OaMeetingAttendeeVo> list(OaMeetingAttendeeBo bo, PageQuery pageQuery) {
        return oaMeetingAttendeeService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出会议参会人员列表
     */
    @SaCheckPermission("oa:meetingAttendee:export")
    @Log(title = "会议参会人员", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(OaMeetingAttendeeBo bo, HttpServletResponse response) {
        List<OaMeetingAttendeeVo> list = oaMeetingAttendeeService.queryList(bo);
        ExcelUtil.exportExcel(list, "会议参会人员", OaMeetingAttendeeVo.class, response);
    }

    /**
     * 获取会议参会人员详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("oa:meetingAttendee:query")
    @GetMapping("/{id}")
    public R<OaMeetingAttendeeVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(oaMeetingAttendeeService.queryById(id));
    }

    /**
     * 新增会议参会人员
     */
    @SaCheckPermission("oa:meetingAttendee:add")
    @Log(title = "会议参会人员", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody OaMeetingAttendeeBo bo) {
        return toAjax(oaMeetingAttendeeService.insertByBo(bo));
    }

    /**
     * 修改会议参会人员
     */
    @SaCheckPermission("oa:meetingAttendee:edit")
    @Log(title = "会议参会人员", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody OaMeetingAttendeeBo bo) {
        return toAjax(oaMeetingAttendeeService.updateByBo(bo));
    }

    /**
     * 删除会议参会人员
     *
     * @param ids 主键串
     */
    @SaCheckPermission("oa:meetingAttendee:remove")
    @Log(title = "会议参会人员", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(oaMeetingAttendeeService.deleteWithValidByIds(List.of(ids), true));
    }
}
