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
import org.dromara.app.tpl.domain.bo.TplTemplateBo;
import org.dromara.app.tpl.domain.vo.TplTemplateVo;
import org.dromara.app.tpl.domain.TplTemplate;
import org.dromara.app.tpl.mapper.TplTemplateMapper;
import org.dromara.app.tpl.service.ITplTemplateService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 模板Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-14
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class TplTemplateServiceImpl implements ITplTemplateService {

    private final TplTemplateMapper baseMapper;

    /**
     * 查询模板
     *
     * @param id 主键
     * @return 模板
     */
    @Override
    public TplTemplateVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询模板列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 模板分页列表
     */
    @Override
    public TableDataInfo<TplTemplateVo> queryPageList(TplTemplateBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<TplTemplate> lqw = buildQueryWrapper(bo);
        Page<TplTemplateVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的模板列表
     *
     * @param bo 查询条件
     * @return 模板列表
     */
    @Override
    public List<TplTemplateVo> queryList(TplTemplateBo bo) {
        LambdaQueryWrapper<TplTemplate> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<TplTemplate> buildQueryWrapper(TplTemplateBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<TplTemplate> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(TplTemplate::getId);
        lqw.like(StringUtils.isNotBlank(bo.getTemplateName()), TplTemplate::getTemplateName, bo.getTemplateName());
        lqw.eq(bo.getProjectTypeId() != null, TplTemplate::getProjectTypeId, bo.getProjectTypeId());
        lqw.eq(StringUtils.isNotBlank(bo.getConfigCode()), TplTemplate::getConfigCode, bo.getConfigCode());
        lqw.eq(StringUtils.isNotBlank(bo.getTemplateDesc()), TplTemplate::getTemplateDesc, bo.getTemplateDesc());
        return lqw;
    }

    /**
     * 新增模板
     *
     * @param bo 模板
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(TplTemplateBo bo) {
        TplTemplate add = MapstructUtils.convert(bo, TplTemplate.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改模板
     *
     * @param bo 模板
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(TplTemplateBo bo) {
        TplTemplate update = MapstructUtils.convert(bo, TplTemplate.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(TplTemplate entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除模板信息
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
