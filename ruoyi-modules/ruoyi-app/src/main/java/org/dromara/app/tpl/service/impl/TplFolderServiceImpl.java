package org.dromara.app.tpl.service.impl;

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
import org.dromara.app.tpl.domain.bo.TplFolderBo;
import org.dromara.app.tpl.domain.vo.TplFolderVo;
import org.dromara.app.tpl.domain.TplFolder;
import org.dromara.app.tpl.mapper.TplFolderMapper;
import org.dromara.app.tpl.service.ITplFolderService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 模板文件夹Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-14
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class TplFolderServiceImpl implements ITplFolderService {

    private final TplFolderMapper baseMapper;

    /**
     * 查询模板文件夹
     *
     * @param id 主键
     * @return 模板文件夹
     */
    @Override
    public TplFolderVo queryById(Long id){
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
    public TableDataInfo<TplFolderVo> queryPageList(TplFolderBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<TplFolder> lqw = buildQueryWrapper(bo);
        Page<TplFolderVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的模板文件夹列表
     *
     * @param bo 查询条件
     * @return 模板文件夹列表
     */
    @Override
    public List<TplFolderVo> queryList(TplFolderBo bo) {
        LambdaQueryWrapper<TplFolder> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<TplFolder> buildQueryWrapper(TplFolderBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<TplFolder> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(TplFolder::getId);
        lqw.eq(bo.getPid() != null, TplFolder::getPid, bo.getPid());
        lqw.eq(bo.getTemplateId() != null, TplFolder::getTemplateId, bo.getTemplateId());
        lqw.like(StringUtils.isNotBlank(bo.getFolderName()), TplFolder::getFolderName, bo.getFolderName());
        lqw.eq(StringUtils.isNotBlank(bo.getFolderDesc()), TplFolder::getFolderDesc, bo.getFolderDesc());
        lqw.eq(bo.getMaxFileSizeMb() != null, TplFolder::getMaxFileSizeMb, bo.getMaxFileSizeMb());
        lqw.eq(bo.getSortNo() != null, TplFolder::getSortNo, bo.getSortNo());
        return lqw;
    }

    /**
     * 新增模板文件夹
     *
     * @param bo 模板文件夹
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(TplFolderBo bo) {
        TplFolder add = MapstructUtils.convert(bo, TplFolder.class);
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
    public Boolean updateByBo(TplFolderBo bo) {
        TplFolder update = MapstructUtils.convert(bo, TplFolder.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(TplFolder entity){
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
