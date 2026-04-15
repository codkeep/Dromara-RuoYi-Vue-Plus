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
import org.dromara.system.domain.bo.SysCodeRuleBo;
import org.dromara.system.domain.vo.SysCodeRuleVo;
import org.dromara.system.domain.SysCodeRule;
import org.dromara.system.mapper.SysCodeRuleMapper;
import org.dromara.system.service.ISysCodeRuleService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 编码规则主Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class SysCodeRuleServiceImpl implements ISysCodeRuleService {

    private final SysCodeRuleMapper baseMapper;

    /**
     * 查询编码规则主
     *
     * @param id 主键
     * @return 编码规则主
     */
    @Override
    public SysCodeRuleVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询编码规则主列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 编码规则主分页列表
     */
    @Override
    public TableDataInfo<SysCodeRuleVo> queryPageList(SysCodeRuleBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<SysCodeRule> lqw = buildQueryWrapper(bo);
        Page<SysCodeRuleVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的编码规则主列表
     *
     * @param bo 查询条件
     * @return 编码规则主列表
     */
    @Override
    public List<SysCodeRuleVo> queryList(SysCodeRuleBo bo) {
        LambdaQueryWrapper<SysCodeRule> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<SysCodeRule> buildQueryWrapper(SysCodeRuleBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<SysCodeRule> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(SysCodeRule::getId);
        lqw.like(StringUtils.isNotBlank(bo.getRuleName()), SysCodeRule::getRuleName, bo.getRuleName());
        lqw.eq(StringUtils.isNotBlank(bo.getRuleCode()), SysCodeRule::getRuleCode, bo.getRuleCode());
        lqw.eq(StringUtils.isNotBlank(bo.getBizType()), SysCodeRule::getBizType, bo.getBizType());
        lqw.eq(StringUtils.isNotBlank(bo.getRuleDesc()), SysCodeRule::getRuleDesc, bo.getRuleDesc());
        lqw.eq(StringUtils.isNotBlank(bo.getSeparatorSymbol()), SysCodeRule::getSeparatorSymbol, bo.getSeparatorSymbol());
        lqw.eq(StringUtils.isNotBlank(bo.getSegmentConfigJson()), SysCodeRule::getSegmentConfigJson, bo.getSegmentConfigJson());
        return lqw;
    }

    /**
     * 新增编码规则主
     *
     * @param bo 编码规则主
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(SysCodeRuleBo bo) {
        SysCodeRule add = MapstructUtils.convert(bo, SysCodeRule.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改编码规则主
     *
     * @param bo 编码规则主
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(SysCodeRuleBo bo) {
        SysCodeRule update = MapstructUtils.convert(bo, SysCodeRule.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(SysCodeRule entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除编码规则主信息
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
