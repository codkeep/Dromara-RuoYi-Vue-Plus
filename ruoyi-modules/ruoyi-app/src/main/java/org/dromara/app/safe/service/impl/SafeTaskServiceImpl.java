package org.dromara.app.safe.service.impl;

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
import org.dromara.app.safe.domain.bo.SafeTaskBo;
import org.dromara.app.safe.domain.vo.SafeTaskVo;
import org.dromara.app.safe.domain.SafeTask;
import org.dromara.app.safe.mapper.SafeTaskMapper;
import org.dromara.app.safe.service.ISafeTaskService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 安全任务主Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class SafeTaskServiceImpl implements ISafeTaskService {

    private final SafeTaskMapper baseMapper;

    /**
     * 查询安全任务主
     *
     * @param id 主键
     * @return 安全任务主
     */
    @Override
    public SafeTaskVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询安全任务主列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 安全任务主分页列表
     */
    @Override
    public TableDataInfo<SafeTaskVo> queryPageList(SafeTaskBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<SafeTask> lqw = buildQueryWrapper(bo);
        Page<SafeTaskVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的安全任务主列表
     *
     * @param bo 查询条件
     * @return 安全任务主列表
     */
    @Override
    public List<SafeTaskVo> queryList(SafeTaskBo bo) {
        LambdaQueryWrapper<SafeTask> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<SafeTask> buildQueryWrapper(SafeTaskBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<SafeTask> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(SafeTask::getId);
        lqw.eq(bo.getProjectId() != null, SafeTask::getProjectId, bo.getProjectId());
        lqw.like(StringUtils.isNotBlank(bo.getTaskName()), SafeTask::getTaskName, bo.getTaskName());
        lqw.eq(bo.getTaskType() != null, SafeTask::getTaskType, bo.getTaskType());
        lqw.eq(bo.getExecuteFrequencyId() != null, SafeTask::getExecuteFrequencyId, bo.getExecuteFrequencyId());
        lqw.eq(bo.getTaskStatus() != null, SafeTask::getTaskStatus, bo.getTaskStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getTaskDesc()), SafeTask::getTaskDesc, bo.getTaskDesc());
        lqw.eq(bo.getLastExecuteTime() != null, SafeTask::getLastExecuteTime, bo.getLastExecuteTime());
        return lqw;
    }

    /**
     * 新增安全任务主
     *
     * @param bo 安全任务主
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(SafeTaskBo bo) {
        SafeTask add = MapstructUtils.convert(bo, SafeTask.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改安全任务主
     *
     * @param bo 安全任务主
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(SafeTaskBo bo) {
        SafeTask update = MapstructUtils.convert(bo, SafeTask.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(SafeTask entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除安全任务主信息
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
