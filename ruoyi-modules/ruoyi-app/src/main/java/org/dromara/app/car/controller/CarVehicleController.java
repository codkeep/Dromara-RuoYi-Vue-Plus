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
import org.dromara.app.car.domain.vo.CarVehicleVo;
import org.dromara.app.car.domain.bo.CarVehicleBo;
import org.dromara.app.car.service.ICarVehicleService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 车辆主
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/car/vehicle")
public class CarVehicleController extends BaseController {

    private final ICarVehicleService carVehicleService;

    /**
     * 查询车辆主列表
     */
    @SaCheckPermission("car:vehicle:list")
    @GetMapping("/list")
    public TableDataInfo<CarVehicleVo> list(CarVehicleBo bo, PageQuery pageQuery) {
        return carVehicleService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出车辆主列表
     */
    @SaCheckPermission("car:vehicle:export")
    @Log(title = "车辆主", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(CarVehicleBo bo, HttpServletResponse response) {
        List<CarVehicleVo> list = carVehicleService.queryList(bo);
        ExcelUtil.exportExcel(list, "车辆主", CarVehicleVo.class, response);
    }

    /**
     * 获取车辆主详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("car:vehicle:query")
    @GetMapping("/{id}")
    public R<CarVehicleVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(carVehicleService.queryById(id));
    }

    /**
     * 新增车辆主
     */
    @SaCheckPermission("car:vehicle:add")
    @Log(title = "车辆主", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody CarVehicleBo bo) {
        return toAjax(carVehicleService.insertByBo(bo));
    }

    /**
     * 修改车辆主
     */
    @SaCheckPermission("car:vehicle:edit")
    @Log(title = "车辆主", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody CarVehicleBo bo) {
        return toAjax(carVehicleService.updateByBo(bo));
    }

    /**
     * 删除车辆主
     *
     * @param ids 主键串
     */
    @SaCheckPermission("car:vehicle:remove")
    @Log(title = "车辆主", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(carVehicleService.deleteWithValidByIds(List.of(ids), true));
    }
}
