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
import org.dromara.app.car.domain.vo.CarReturnRecordVo;
import org.dromara.app.car.domain.bo.CarReturnRecordBo;
import org.dromara.app.car.service.ICarReturnRecordService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 还车登记
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/car/returnRecord")
public class CarReturnRecordController extends BaseController {

    private final ICarReturnRecordService carReturnRecordService;

    /**
     * 查询还车登记列表
     */
    @SaCheckPermission("car:returnRecord:list")
    @GetMapping("/list")
    public TableDataInfo<CarReturnRecordVo> list(CarReturnRecordBo bo, PageQuery pageQuery) {
        return carReturnRecordService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出还车登记列表
     */
    @SaCheckPermission("car:returnRecord:export")
    @Log(title = "还车登记", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(CarReturnRecordBo bo, HttpServletResponse response) {
        List<CarReturnRecordVo> list = carReturnRecordService.queryList(bo);
        ExcelUtil.exportExcel(list, "还车登记", CarReturnRecordVo.class, response);
    }

    /**
     * 获取还车登记详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("car:returnRecord:query")
    @GetMapping("/{id}")
    public R<CarReturnRecordVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(carReturnRecordService.queryById(id));
    }

    /**
     * 打印还车记录文件下载
     */
    @SaCheckPermission("car:returnRecord:query")
    @GetMapping("/print/{id}")
    public void downloadPrintFile(@NotNull(message = "主键不能为空")
                                  @PathVariable Long id,
                                  HttpServletResponse response) throws Exception {
        carReturnRecordService.downloadPrintFile(id, response);
    }

    /**
     * 新增还车登记
     */
    @SaCheckPermission("car:returnRecord:add")
    @Log(title = "还车登记", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody CarReturnRecordBo bo) {
        return toAjax(carReturnRecordService.insertByBo(bo));
    }

    /**
     * 修改还车登记
     */
    @SaCheckPermission("car:returnRecord:edit")
    @Log(title = "还车登记", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody CarReturnRecordBo bo) {
        return toAjax(carReturnRecordService.updateByBo(bo));
    }

    /**
     * 删除还车登记
     *
     * @param ids 主键串
     */
    @SaCheckPermission("car:returnRecord:remove")
    @Log(title = "还车登记", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(carReturnRecordService.deleteWithValidByIds(List.of(ids), true));
    }
}
