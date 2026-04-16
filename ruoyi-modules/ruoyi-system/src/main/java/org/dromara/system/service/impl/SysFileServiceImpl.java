package org.dromara.system.service.impl;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.crypto.digest.DigestUtil;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StreamUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.core.utils.file.FileUtils;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.system.config.SysFileLocalProperties;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.SysFileBo;
import org.dromara.system.domain.vo.SysFileVo;
import org.dromara.system.domain.SysFile;
import org.dromara.system.mapper.SysFileMapper;
import org.dromara.system.service.ISysFileService;
import org.springframework.http.MediaType;
import org.springframework.web.multipart.MultipartFile;
import jakarta.servlet.http.HttpServletResponse;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 文件Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class SysFileServiceImpl implements ISysFileService {

    private final SysFileMapper baseMapper;
    private final SysFileLocalProperties fileLocalProperties;

    /**
     * 查询文件
     *
     * @param id 主键
     * @return 文件
     */
    @Override
    public SysFileVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询文件列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 文件分页列表
     */
    @Override
    public TableDataInfo<SysFileVo> queryPageList(SysFileBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<SysFile> lqw = buildQueryWrapper(bo);
        Page<SysFileVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的文件列表
     *
     * @param bo 查询条件
     * @return 文件列表
     */
    @Override
    public List<SysFileVo> queryList(SysFileBo bo) {
        LambdaQueryWrapper<SysFile> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    @Override
    public List<SysFileVo> listByIds(Collection<Long> ids) {
        return StreamUtils.toList(baseMapper.selectByIds(ids), item -> MapstructUtils.convert(item, SysFileVo.class));
    }

    private LambdaQueryWrapper<SysFile> buildQueryWrapper(SysFileBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<SysFile> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(SysFile::getId);
        lqw.eq(bo.getPid() != null, SysFile::getPid, bo.getPid());
        lqw.eq(bo.getDocumentTypeId() != null, SysFile::getDocumentTypeId, bo.getDocumentTypeId());
        lqw.eq(StringUtils.isNotBlank(bo.getDocumentNo()), SysFile::getDocumentNo, bo.getDocumentNo());
        lqw.eq(StringUtils.isNotBlank(bo.getDocumentVersion()), SysFile::getDocumentVersion, bo.getDocumentVersion());
        lqw.eq(bo.getPublishDate() != null, SysFile::getPublishDate, bo.getPublishDate());
        lqw.eq(StringUtils.isNotBlank(bo.getUpdateReason()), SysFile::getUpdateReason, bo.getUpdateReason());
        lqw.like(StringUtils.isNotBlank(bo.getFileName()), SysFile::getFileName, bo.getFileName());
        lqw.like(StringUtils.isNotBlank(bo.getOriginalFileName()), SysFile::getOriginalFileName, bo.getOriginalFileName());
        lqw.eq(StringUtils.isNotBlank(bo.getFileUrl()), SysFile::getFileUrl, bo.getFileUrl());
        lqw.eq(StringUtils.isNotBlank(bo.getFileSuffix()), SysFile::getFileSuffix, bo.getFileSuffix());
        lqw.eq(bo.getFileSize() != null, SysFile::getFileSize, bo.getFileSize());
        lqw.eq(StringUtils.isNotBlank(bo.getFileMd5()), SysFile::getFileMd5, bo.getFileMd5());
        lqw.eq(StringUtils.isNotBlank(bo.getStorageType()), SysFile::getStorageType, bo.getStorageType());
        lqw.eq(StringUtils.isNotBlank(bo.getBusinessType()), SysFile::getBusinessType, bo.getBusinessType());
        lqw.eq(bo.getBusinessId() != null, SysFile::getBusinessId, bo.getBusinessId());
        lqw.eq(bo.getPosition() != null, SysFile::getPosition, bo.getPosition());
        return lqw;
    }

    /**
     * 新增文件
     *
     * @param bo 文件
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(SysFileBo bo) {
        SysFile add = MapstructUtils.convert(bo, SysFile.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改文件
     *
     * @param bo 文件
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(SysFileBo bo) {
        SysFile update = MapstructUtils.convert(bo, SysFile.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    @Override
    public SysFileVo upload(MultipartFile file, SysFileBo bo) {
        if (file == null || file.isEmpty()) {
            throw new ServiceException("上传文件不能为空");
        }
        String originalFileName = StringUtils.defaultIfBlank(file.getOriginalFilename(), "unknown");
        long sourceFileSize = file.getSize();
        String extension = FileUtil.extName(originalFileName);
        String datePath = DateUtil.format(DateUtil.date(), "yyyy-MM").replace("-", File.separator);
        String storedFileName = IdUtil.fastSimpleUUID() + (StringUtils.isBlank(extension) ? "" : "." + extension);
        String relativePath = datePath + File.separator + storedFileName;
        Path rootPath = resolveStorageRootPath();
        Path storePath = rootPath.resolve(relativePath).normalize();
        if (!storePath.startsWith(rootPath)) {
            throw new ServiceException("非法文件路径");
        }
        try {
            FileUtil.mkdir(rootPath.toFile());
            FileUtil.mkParentDirs(storePath.toFile());
            file.transferTo(storePath.toFile());
        } catch (IOException e) {
            throw new ServiceException("文件保存失败, 存储路径: " + storePath + ", 原因: " + e.getMessage());
        }
        SysFile entity = MapstructUtils.convert(bo, SysFile.class);
        entity.setFileName(relativePath.replace(File.separatorChar, '/'));
        entity.setOriginalFileName(originalFileName);
        entity.setFileSuffix(StringUtils.isBlank(extension) ? "" : "." + extension);
        entity.setFileSize(sourceFileSize);
        entity.setStorageType("local");
        entity.setFileMd5(calculateFileMd5(storePath.toFile()));
        validEntityBeforeSave(entity);
        baseMapper.insert(entity);
        entity.setFileUrl("/system/file/download/" + entity.getId());
        baseMapper.updateById(entity);
        return MapstructUtils.convert(entity, SysFileVo.class);
    }

    @Override
    public void download(Long id, HttpServletResponse response) throws IOException {
        SysFile entity = baseMapper.selectById(id);
        if (entity == null) {
            throw new ServiceException("文件不存在");
        }
        File target = resolveLocalFile(entity);
        if (!target.exists() || !target.isFile()) {
            throw new ServiceException("文件不存在或已被删除");
        }
        FileUtils.setAttachmentResponseHeader(response, entity.getOriginalFileName());
        response.setContentType(MediaType.APPLICATION_OCTET_STREAM_VALUE + "; charset=UTF-8");
        response.setContentLengthLong(target.length());
        FileUtil.writeToStream(target, response.getOutputStream());
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(SysFile entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除文件信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        List<SysFile> files = baseMapper.selectByIds(ids);
        for (SysFile item : files) {
            if (!"local".equalsIgnoreCase(item.getStorageType())) {
                continue;
            }
            File target = resolveLocalFile(item);
            if (target.exists() && target.isFile()) {
                FileUtil.del(target);
            }
        }
        return baseMapper.deleteByIds(ids) > 0;
    }

    private File resolveLocalFile(SysFile entity) {
        String relativePath = StringUtils.defaultString(entity.getFileName()).replace('/', File.separatorChar);
        Path rootPath = resolveStorageRootPath();
        Path targetPath = rootPath.resolve(relativePath).normalize();
        if (!targetPath.startsWith(rootPath)) {
            throw new ServiceException("非法文件路径");
        }
        return targetPath.toFile();
    }

    private Path resolveStorageRootPath() {
        String configuredPath = StringUtils.defaultIfBlank(StringUtils.trim(fileLocalProperties.getStoragePath()), "./upload/sys-file");
        Path rootPath = Paths.get(configuredPath);
        if (!rootPath.isAbsolute()) {
            rootPath = Paths.get(System.getProperty("user.dir"), configuredPath);
        }
        return rootPath.normalize().toAbsolutePath();
    }

    private String calculateFileMd5(File file) {
        try {
            return DigestUtil.md5Hex(file);
        } catch (Exception e) {
            log.warn("calculate file md5 failed: {}", e.getMessage());
            return "";
        }
    }
}
