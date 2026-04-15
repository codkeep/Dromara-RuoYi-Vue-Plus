package org.dromara.app.pj.service.impl;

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
import org.dromara.app.pj.domain.bo.PjFolderBo;
import org.dromara.app.pj.domain.vo.PjFolderVo;
import org.dromara.app.pj.domain.PjFolder;
import org.dromara.app.pj.mapper.PjFolderMapper;
import org.dromara.app.pj.service.IPjFolderService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 模板文件夹Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class PjFolderServiceImpl implements IPjFolderService {

    private final PjFolderMapper baseMapper;

    /**
     * 查询模板文件夹
     *
     * @param id 主键
     * @return 模板文件夹
     */
    @Override
    public PjFolderVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询模板文件夹列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 模板文件夹分页列表
     */
    @Override
    public TableDataInfo<PjFolderVo> queryPageList(PjFolderBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PjFolder> lqw = buildQueryWrapper(bo);
        Page<PjFolderVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的模板文件夹列表
     *
     * @param bo 查询条件
     * @return 模板文件夹列表
     */
    @Override
    public List<PjFolderVo> queryList(PjFolderBo bo) {
        LambdaQueryWrapper<PjFolder> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<PjFolder> buildQueryWrapper(PjFolderBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PjFolder> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(PjFolder::getId);
        lqw.eq(bo.getPid() != null, PjFolder::getPid, bo.getPid());
        lqw.eq(bo.getProjectId() != null, PjFolder::getProjectId, bo.getProjectId());
        lqw.like(StringUtils.isNotBlank(bo.getFolderName()), PjFolder::getFolderName, bo.getFolderName());
        lqw.eq(StringUtils.isNotBlank(bo.getFolderDesc()), PjFolder::getFolderDesc, bo.getFolderDesc());
        lqw.eq(bo.getMaxFileSizeMb() != null, PjFolder::getMaxFileSizeMb, bo.getMaxFileSizeMb());
        lqw.eq(bo.getSortNo() != null, PjFolder::getSortNo, bo.getSortNo());
        return lqw;
    }

    /**
     * 新增模板文件夹
     *
     * @param bo 模板文件夹
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(PjFolderBo bo) {
        PjFolder add = MapstructUtils.convert(bo, PjFolder.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改模板文件夹
     *
     * @param bo 模板文件夹
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(PjFolderBo bo) {
        PjFolder update = MapstructUtils.convert(bo, PjFolder.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PjFolder entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除模板文件夹信息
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
