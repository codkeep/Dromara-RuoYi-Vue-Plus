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
import org.dromara.app.tpl.domain.bo.TplStageBo;
import org.dromara.app.tpl.domain.vo.TplStageVo;
import org.dromara.app.tpl.domain.TplStage;
import org.dromara.app.tpl.mapper.TplStageMapper;
import org.dromara.app.tpl.service.ITplStageService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 模板阶段Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-14
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class TplStageServiceImpl implements ITplStageService {

    private final TplStageMapper baseMapper;

    /**
     * 查询模板阶段
     *
     * @param id 主键
     * @return 模板阶段
     */
    @Override
    public TplStageVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询模板阶段列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 模板阶段分页列表
     */
    @Override
    public TableDataInfo<TplStageVo> queryPageList(TplStageBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<TplStage> lqw = buildQueryWrapper(bo);
        Page<TplStageVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的模板阶段列表
     *
     * @param bo 查询条件
     * @return 模板阶段列表
     */
    @Override
    public List<TplStageVo> queryList(TplStageBo bo) {
        LambdaQueryWrapper<TplStage> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<TplStage> buildQueryWrapper(TplStageBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<TplStage> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(TplStage::getId);
        lqw.eq(bo.getTemplateId() != null, TplStage::getTemplateId, bo.getTemplateId());
        lqw.like(StringUtils.isNotBlank(bo.getStageName()), TplStage::getStageName, bo.getStageName());
        lqw.eq(bo.getSortNo() != null, TplStage::getSortNo, bo.getSortNo());
        return lqw;
    }

    /**
     * 新增模板阶段
     *
     * @param bo 模板阶段
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(TplStageBo bo) {
        TplStage add = MapstructUtils.convert(bo, TplStage.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改模板阶段
     *
     * @param bo 模板阶段
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(TplStageBo bo) {
        TplStage update = MapstructUtils.convert(bo, TplStage.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(TplStage entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除模板阶段信息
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
