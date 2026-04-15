package org.dromara.system.service.impl;

import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.SysFileBo;
import org.dromara.system.domain.vo.SysFileVo;
import org.dromara.system.domain.SysFile;
import org.dromara.system.mapper.SysFileMapper;
import org.dromara.system.service.ISysFileService;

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
        return baseMapper.deleteByIds(ids) > 0;
    }
}
