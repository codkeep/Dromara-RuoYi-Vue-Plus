package org.dromara.app.co.service.impl;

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
import org.dromara.app.co.domain.bo.CoSubcontractorEvaluationBo;
import org.dromara.app.co.domain.vo.CoSubcontractorEvaluationVo;
import org.dromara.app.co.domain.CoSubcontractorEvaluation;
import org.dromara.app.co.mapper.CoSubcontractorEvaluationMapper;
import org.dromara.app.co.service.ICoSubcontractorEvaluationService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 分包商综合评价Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class CoSubcontractorEvaluationServiceImpl implements ICoSubcontractorEvaluationService {

    private final CoSubcontractorEvaluationMapper baseMapper;

    /**
     * 查询分包商综合评价
     *
     * @param id 主键
     * @return 分包商综合评价
     */
    @Override
    public CoSubcontractorEvaluationVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询分包商综合评价列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 分包商综合评价分页列表
     */
    @Override
    public TableDataInfo<CoSubcontractorEvaluationVo> queryPageList(CoSubcontractorEvaluationBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<CoSubcontractorEvaluation> lqw = buildQueryWrapper(bo);
        Page<CoSubcontractorEvaluationVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的分包商综合评价列表
     *
     * @param bo 查询条件
     * @return 分包商综合评价列表
     */
    @Override
    public List<CoSubcontractorEvaluationVo> queryList(CoSubcontractorEvaluationBo bo) {
        LambdaQueryWrapper<CoSubcontractorEvaluation> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<CoSubcontractorEvaluation> buildQueryWrapper(CoSubcontractorEvaluationBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<CoSubcontractorEvaluation> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(CoSubcontractorEvaluation::getId);
        lqw.like(StringUtils.isNotBlank(bo.getSubcontractorName()), CoSubcontractorEvaluation::getSubcontractorName, bo.getSubcontractorName());
        lqw.eq(bo.getContractId() != null, CoSubcontractorEvaluation::getContractId, bo.getContractId());
        lqw.eq(bo.getQualityScore() != null, CoSubcontractorEvaluation::getQualityScore, bo.getQualityScore());
        lqw.eq(bo.getSafetyScore() != null, CoSubcontractorEvaluation::getSafetyScore, bo.getSafetyScore());
        lqw.eq(bo.getScheduleScore() != null, CoSubcontractorEvaluation::getScheduleScore, bo.getScheduleScore());
        lqw.eq(bo.getTotalScore() != null, CoSubcontractorEvaluation::getTotalScore, bo.getTotalScore());
        lqw.eq(StringUtils.isNotBlank(bo.getEvaluationLevel()), CoSubcontractorEvaluation::getEvaluationLevel, bo.getEvaluationLevel());
        lqw.eq(StringUtils.isNotBlank(bo.getEvaluationContent()), CoSubcontractorEvaluation::getEvaluationContent, bo.getEvaluationContent());
        lqw.eq(bo.getEvaluatorUserId() != null, CoSubcontractorEvaluation::getEvaluatorUserId, bo.getEvaluatorUserId());
        lqw.eq(bo.getEvaluationTime() != null, CoSubcontractorEvaluation::getEvaluationTime, bo.getEvaluationTime());
        return lqw;
    }

    /**
     * 新增分包商综合评价
     *
     * @param bo 分包商综合评价
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(CoSubcontractorEvaluationBo bo) {
        CoSubcontractorEvaluation add = MapstructUtils.convert(bo, CoSubcontractorEvaluation.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改分包商综合评价
     *
     * @param bo 分包商综合评价
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(CoSubcontractorEvaluationBo bo) {
        CoSubcontractorEvaluation update = MapstructUtils.convert(bo, CoSubcontractorEvaluation.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(CoSubcontractorEvaluation entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除分包商综合评价信息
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
