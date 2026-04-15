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
import org.dromara.app.tpl.domain.bo.TplPostBo;
import org.dromara.app.tpl.domain.vo.TplPostVo;
import org.dromara.app.tpl.domain.TplPost;
import org.dromara.app.tpl.mapper.TplPostMapper;
import org.dromara.app.tpl.service.ITplPostService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 模板岗位Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-14
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class TplPostServiceImpl implements ITplPostService {

    private final TplPostMapper baseMapper;

    /**
     * 查询模板岗位
     *
     * @param id 主键
     * @return 模板岗位
     */
    @Override
    public TplPostVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询模板岗位列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 模板岗位分页列表
     */
    @Override
    public TableDataInfo<TplPostVo> queryPageList(TplPostBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<TplPost> lqw = buildQueryWrapper(bo);
        Page<TplPostVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的模板岗位列表
     *
     * @param bo 查询条件
     * @return 模板岗位列表
     */
    @Override
    public List<TplPostVo> queryList(TplPostBo bo) {
        LambdaQueryWrapper<TplPost> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<TplPost> buildQueryWrapper(TplPostBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<TplPost> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(TplPost::getId);
        lqw.eq(bo.getTemplateTypeId() != null, TplPost::getTemplateTypeId, bo.getTemplateTypeId());
        lqw.like(StringUtils.isNotBlank(bo.getPostName()), TplPost::getPostName, bo.getPostName());
        lqw.eq(StringUtils.isNotBlank(bo.getPostDesc()), TplPost::getPostDesc, bo.getPostDesc());
        lqw.eq(bo.getSortNo() != null, TplPost::getSortNo, bo.getSortNo());
        return lqw;
    }

    /**
     * 新增模板岗位
     *
     * @param bo 模板岗位
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(TplPostBo bo) {
        TplPost add = MapstructUtils.convert(bo, TplPost.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改模板岗位
     *
     * @param bo 模板岗位
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(TplPostBo bo) {
        TplPost update = MapstructUtils.convert(bo, TplPost.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(TplPost entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除模板岗位信息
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
