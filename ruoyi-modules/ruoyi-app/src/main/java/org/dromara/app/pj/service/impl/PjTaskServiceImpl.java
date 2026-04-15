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
import org.dromara.app.pj.domain.bo.PjTaskBo;
import org.dromara.app.pj.domain.vo.PjTaskVo;
import org.dromara.app.pj.domain.PjTask;
import org.dromara.app.pj.mapper.PjTaskMapper;
import org.dromara.app.pj.service.IPjTaskService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 任务主Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class PjTaskServiceImpl implements IPjTaskService {

    private final PjTaskMapper baseMapper;

    /**
     * 查询任务主
     *
     * @param id 主键
     * @return 任务主
     */
    @Override
    public PjTaskVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询任务主列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 任务主分页列表
     */
    @Override
    public TableDataInfo<PjTaskVo> queryPageList(PjTaskBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PjTask> lqw = buildQueryWrapper(bo);
        Page<PjTaskVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的任务主列表
     *
     * @param bo 查询条件
     * @return 任务主列表
     */
    @Override
    public List<PjTaskVo> queryList(PjTaskBo bo) {
        LambdaQueryWrapper<PjTask> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<PjTask> buildQueryWrapper(PjTaskBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PjTask> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(PjTask::getId);
        lqw.eq(bo.getProjectId() != null, PjTask::getProjectId, bo.getProjectId());
        lqw.like(StringUtils.isNotBlank(bo.getTaskName()), PjTask::getTaskName, bo.getTaskName());
        lqw.eq(StringUtils.isNotBlank(bo.getTaskDesc()), PjTask::getTaskDesc, bo.getTaskDesc());
        lqw.eq(bo.getPriorityId() != null, PjTask::getPriorityId, bo.getPriorityId());
        lqw.eq(bo.getFolderId() != null, PjTask::getFolderId, bo.getFolderId());
        lqw.eq(bo.getCycleFrequencyId() != null, PjTask::getCycleFrequencyId, bo.getCycleFrequencyId());
        lqw.eq(bo.getStartTime() != null, PjTask::getStartTime, bo.getStartTime());
        lqw.eq(bo.getEndTime() != null, PjTask::getEndTime, bo.getEndTime());
        lqw.eq(bo.getAssignMode() != null, PjTask::getAssignMode, bo.getAssignMode());
        lqw.eq(bo.getAssignRoleId() != null, PjTask::getAssignRoleId, bo.getAssignRoleId());
        lqw.eq(bo.getAssignUserId() != null, PjTask::getAssignUserId, bo.getAssignUserId());
        lqw.eq(bo.getTaskStatus() != null, PjTask::getTaskStatus, bo.getTaskStatus());
        return lqw;
    }

    /**
     * 新增任务主
     *
     * @param bo 任务主
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(PjTaskBo bo) {
        PjTask add = MapstructUtils.convert(bo, PjTask.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改任务主
     *
     * @param bo 任务主
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(PjTaskBo bo) {
        PjTask update = MapstructUtils.convert(bo, PjTask.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PjTask entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除任务主信息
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
