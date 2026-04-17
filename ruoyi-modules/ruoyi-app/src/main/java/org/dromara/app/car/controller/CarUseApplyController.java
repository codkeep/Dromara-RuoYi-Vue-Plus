package org.dromara.app.car.controller;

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
import org.dromara.app.car.domain.vo.CarUseApplyVo;
import org.dromara.app.car.domain.bo.CarUseApplyBo;
import org.dromara.app.car.service.ICarUseApplyService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 出车申请
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/car/useApply")
public class CarUseApplyController extends BaseController {

    private final ICarUseApplyService carUseApplyService;

    /**
     * 查询出车申请列表
     */
    @SaCheckPermission("car:useApply:list")
    @GetMapping("/list")
    public TableDataInfo<CarUseApplyVo> list(CarUseApplyBo bo, PageQuery pageQuery) {
        return carUseApplyService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出出车申请列表
     */
    @SaCheckPermission("car:useApply:export")
    @Log(title = "出车申请", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(CarUseApplyBo bo, HttpServletResponse response) {
        List<CarUseApplyVo> list = carUseApplyService.queryList(bo);
        ExcelUtil.exportExcel(list, "出车申请", CarUseApplyVo.class, response);
    }

    /**
     * 获取出车申请详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("car:useApply:query")
    @GetMapping("/{id}")
    public R<CarUseApplyVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(carUseApplyService.queryById(id));
    }

    /**
     * 下载派车单
     */
    @SaCheckPermission("car:useApply:query")
    @GetMapping("/dispatchSheet/{id}")
    public void downloadDispatchSheet(@NotNull(message = "主键不能为空")
                                      @PathVariable Long id,
                                      HttpServletResponse response) throws Exception {
        carUseApplyService.downloadDispatchSheet(id, response);
    }

    /**
     * 新增出车申请
     */
    @SaCheckPermission("car:useApply:add")
    @Log(title = "出车申请", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody CarUseApplyBo bo) {
        return toAjax(carUseApplyService.insertByBo(bo));
    }

    /**
     * 修改出车申请
     */
    @SaCheckPermission("car:useApply:edit")
    @Log(title = "出车申请", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody CarUseApplyBo bo) {
        return toAjax(carUseApplyService.updateByBo(bo));
    }

    /**
     * 删除出车申请
     *
     * @param ids 主键串
     */
    @SaCheckPermission("car:useApply:remove")
    @Log(title = "出车申请", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(carUseApplyService.deleteWithValidByIds(List.of(ids), true));
    }
}
