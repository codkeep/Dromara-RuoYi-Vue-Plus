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
import org.dromara.app.pj.domain.bo.PjProjectProgressBo;
import org.dromara.app.pj.domain.vo.PjProjectProgressVo;
import org.dromara.app.pj.domain.PjProjectProgress;
import org.dromara.app.pj.mapper.PjProjectProgressMapper;
import org.dromara.app.pj.service.IPjProjectProgressService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 项目进度Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class PjProjectProgressServiceImpl implements IPjProjectProgressService {

    private final PjProjectProgressMapper baseMapper;

    /**
     * 查询项目进度
     *
     * @param id 主键
     * @return 项目进度
     */
    @Override
    public PjProjectProgressVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询项目进度列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 项目进度分页列表
     */
    @Override
    public TableDataInfo<PjProjectProgressVo> queryPageList(PjProjectProgressBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PjProjectProgress> lqw = buildQueryWrapper(bo);
        Page<PjProjectProgressVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的项目进度列表
     *
     * @param bo 查询条件
     * @return 项目进度列表
     */
    @Override
    public List<PjProjectProgressVo> queryList(PjProjectProgressBo bo) {
        LambdaQueryWrapper<PjProjectProgress> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<PjProjectProgress> buildQueryWrapper(PjProjectProgressBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PjProjectProgress> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(PjProjectProgress::getId);
        lqw.eq(bo.getProjectId() != null, PjProjectProgress::getProjectId, bo.getProjectId());
        lqw.eq(bo.getProjectProgress() != null, PjProjectProgress::getProjectProgress, bo.getProjectProgress());
        lqw.eq(bo.getProjectStatusId() != null, PjProjectProgress::getProjectStatusId, bo.getProjectStatusId());
        lqw.eq(bo.getCurrentStageId() != null, PjProjectProgress::getCurrentStageId, bo.getCurrentStageId());
        lqw.eq(bo.getExpectedFinishDate() != null, PjProjectProgress::getExpectedFinishDate, bo.getExpectedFinishDate());
        lqw.eq(bo.getRemainingDurationDays() != null, PjProjectProgress::getRemainingDurationDays, bo.getRemainingDurationDays());
        return lqw;
    }

    /**
     * 新增项目进度
     *
     * @param bo 项目进度
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(PjProjectProgressBo bo) {
        PjProjectProgress add = MapstructUtils.convert(bo, PjProjectProgress.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改项目进度
     *
     * @param bo 项目进度
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(PjProjectProgressBo bo) {
        PjProjectProgress update = MapstructUtils.convert(bo, PjProjectProgress.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PjProjectProgress entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除项目进度信息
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
