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
import org.dromara.system.domain.vo.SysFileVo;
import org.dromara.system.domain.vo.SysFileUploadVo;
import org.dromara.system.domain.bo.SysFileBo;
import org.dromara.system.service.ISysFileService;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.springframework.http.MediaType;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

/**
 * 文件
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/system/file")
public class SysFileController extends BaseController {

    private final ISysFileService sysFileService;

    /**
     * 查询文件列表
     */
    @SaCheckPermission("system:file:list")
    @GetMapping("/list")
    public TableDataInfo<SysFileVo> list(SysFileBo bo, PageQuery pageQuery) {
        return sysFileService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出文件列表
     */
    @SaCheckPermission("system:file:export")
    @Log(title = "文件", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(SysFileBo bo, HttpServletResponse response) {
        List<SysFileVo> list = sysFileService.queryList(bo);
        ExcelUtil.exportExcel(list, "文件", SysFileVo.class, response);
    }

    /**
     * 获取文件详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("system:file:query")
    @GetMapping("/{id}")
    public R<SysFileVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(sysFileService.queryById(id));
    }

    /**
     * 新增文件
     */
    @SaCheckPermission("system:file:add")
    @Log(title = "文件", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody SysFileBo bo) {
        return toAjax(sysFileService.insertByBo(bo));
    }

    /**
     * 上传本地文件并写入 sys_file
     */
    @SaCheckPermission("system:file:add")
    @Log(title = "文件", businessType = BusinessType.INSERT)
    @RepeatSubmit
    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public R<SysFileUploadVo> upload(@RequestPart("file") MultipartFile file, SysFileBo bo) {
        SysFileVo fileVo = sysFileService.upload(file, bo);
        SysFileUploadVo uploadVo = new SysFileUploadVo();
        uploadVo.setFileId(String.valueOf(fileVo.getId()));
        uploadVo.setFileName(fileVo.getOriginalFileName());
        uploadVo.setUrl(fileVo.getFileUrl());
        return R.ok(uploadVo);
    }

    /**
     * 根据ID串查询文件信息
     */
    @SaCheckPermission("system:file:query")
    @GetMapping("/listByIds/{ids}")
    public R<List<SysFileVo>> listByIds(@NotEmpty(message = "主键不能为空")
                                        @PathVariable Long[] ids) {
        return R.ok(sysFileService.listByIds(List.of(ids)));
    }

    /**
     * 下载文件
     */
    @SaCheckPermission("system:file:query")
    @GetMapping("/download/{id}")
    public void download(@NotNull(message = "主键不能为空")
                         @PathVariable Long id,
                         HttpServletResponse response) throws IOException {
        sysFileService.download(id, response);
    }

    /**
     * 修改文件
     */
    @SaCheckPermission("system:file:edit")
    @Log(title = "文件", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody SysFileBo bo) {
        return toAjax(sysFileService.updateByBo(bo));
    }

    /**
     * 删除文件
     *
     * @param ids 主键串
     */
    @SaCheckPermission("system:file:remove")
    @Log(title = "文件", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(sysFileService.deleteWithValidByIds(List.of(ids), true));
    }
}
