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
import org.dromara.app.tpl.domain.bo.TplTaskBo;
import org.dromara.app.tpl.domain.vo.TplTaskVo;
import org.dromara.app.tpl.domain.TplTask;
import org.dromara.app.tpl.mapper.TplTaskMapper;
import org.dromara.app.tpl.service.ITplTaskService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 模板任务Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-14
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class TplTaskServiceImpl implements ITplTaskService {

    private final TplTaskMapper baseMapper;

    /**
     * 查询模板任务
     *
     * @param id 主键
     * @return 模板任务
     */
    @Override
    public TplTaskVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询模板任务列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 模板任务分页列表
     */
    @Override
    public TableDataInfo<TplTaskVo> queryPageList(TplTaskBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<TplTask> lqw = buildQueryWrapper(bo);
        Page<TplTaskVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的模板任务列表
     *
     * @param bo 查询条件
     * @return 模板任务列表
     */
    @Override
    public List<TplTaskVo> queryList(TplTaskBo bo) {
        LambdaQueryWrapper<TplTask> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<TplTask> buildQueryWrapper(TplTaskBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<TplTask> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(TplTask::getId);
        lqw.eq(bo.getFolderId() != null, TplTask::getFolderId, bo.getFolderId());
        lqw.like(StringUtils.isNotBlank(bo.getTaskName()), TplTask::getTaskName, bo.getTaskName());
        lqw.eq(StringUtils.isNotBlank(bo.getTaskDesc()), TplTask::getTaskDesc, bo.getTaskDesc());
        lqw.eq(StringUtils.isNotBlank(bo.getTaskType()), TplTask::getTaskType, bo.getTaskType());
        lqw.eq(bo.getCycleFrequencyId() != null, TplTask::getCycleFrequencyId, bo.getCycleFrequencyId());
        lqw.eq(bo.getTaskPriorityId() != null, TplTask::getTaskPriorityId, bo.getTaskPriorityId());
        lqw.eq(bo.getSortNo() != null, TplTask::getSortNo, bo.getSortNo());
        return lqw;
    }

    /**
     * 新增模板任务
     *
     * @param bo 模板任务
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(TplTaskBo bo) {
        TplTask add = MapstructUtils.convert(bo, TplTask.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改模板任务
     *
     * @param bo 模板任务
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(TplTaskBo bo) {
        TplTask update = MapstructUtils.convert(bo, TplTask.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(TplTask entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除模板任务信息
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
