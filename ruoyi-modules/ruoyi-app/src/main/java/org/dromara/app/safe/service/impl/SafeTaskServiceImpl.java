package org.dromara.app.safe.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.app.safe.domain.SafeTask;
import org.dromara.app.safe.domain.SafeTaskExecute;
import org.dromara.app.safe.domain.SafeTaskExecuteHistory;
import org.dromara.app.safe.domain.SafeTaskHistory;
import org.dromara.app.safe.domain.bo.SafeTaskBo;
import org.dromara.app.safe.domain.vo.SafeTaskHistoryVo;
import org.dromara.app.safe.domain.vo.SafeTaskVo;
import org.dromara.app.safe.mapper.SafeTaskExecuteHistoryMapper;
import org.dromara.app.safe.mapper.SafeTaskExecuteMapper;
import org.dromara.app.safe.mapper.SafeTaskHistoryMapper;
import org.dromara.app.safe.mapper.SafeTaskMapper;
import org.dromara.app.safe.service.ISafeTaskService;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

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

    private static final String TASK_BUSINESS_TYPE = "safe_task";
    private static final String TASK_HISTORY_BUSINESS_TYPE = "safe_task_history";
    private static final String TASK_EXECUTE_BUSINESS_TYPE = "safe_task_execute";
    private static final String TASK_EXECUTE_HISTORY_BUSINESS_TYPE = "safe_task_execute_history";
    private static final Integer TASK_FILE_POSITION = 1;

    private final SafeTaskMapper baseMapper;
    private final SafeTaskHistoryMapper safeTaskHistoryMapper;
    private final SafeTaskExecuteMapper safeTaskExecuteMapper;
    private final SafeTaskExecuteHistoryMapper safeTaskExecuteHistoryMapper;
    private final JdbcTemplate jdbcTemplate;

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

    @Override
    public SafeTaskHistoryVo queryHistoryById(Long id) {
        return safeTaskHistoryMapper.selectVoById(id);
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

    @Override
    public TableDataInfo<SafeTaskHistoryVo> queryHistoryPageList(SafeTaskBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<SafeTaskHistory> lqw = buildHistoryQueryWrapper(bo);
        Page<SafeTaskHistoryVo> result = safeTaskHistoryMapper.selectVoPage(pageQuery.build(), lqw);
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

    private LambdaQueryWrapper<SafeTaskHistory> buildHistoryQueryWrapper(SafeTaskBo bo) {
        LambdaQueryWrapper<SafeTaskHistory> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(SafeTaskHistory::getId);
        lqw.eq(bo.getProjectId() != null, SafeTaskHistory::getProjectId, bo.getProjectId());
        lqw.like(StringUtils.isNotBlank(bo.getTaskName()), SafeTaskHistory::getTaskName, bo.getTaskName());
        lqw.eq(bo.getTaskType() != null, SafeTaskHistory::getTaskType, bo.getTaskType());
        lqw.eq(bo.getExecuteFrequencyId() != null, SafeTaskHistory::getExecuteFrequencyId, bo.getExecuteFrequencyId());
        lqw.eq(bo.getTaskStatus() != null, SafeTaskHistory::getTaskStatus, bo.getTaskStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getTaskDesc()), SafeTaskHistory::getTaskDesc, bo.getTaskDesc());
        lqw.eq(bo.getLastExecuteTime() != null, SafeTaskHistory::getLastExecuteTime, bo.getLastExecuteTime());
        lqw.eq(bo.getParams() != null && bo.getParams().get("year") != null, SafeTaskHistory::getYear, bo.getParams().get("year"));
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
            bindTaskFiles(add.getId(), bo.getTemplateFileIds(), TASK_BUSINESS_TYPE);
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
        boolean success = baseMapper.updateById(update) > 0;
        if (success) {
            bindTaskFiles(update.getId(), bo.getTemplateFileIds(), TASK_BUSINESS_TYPE);
        }
        return success;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean archiveByYear(Integer year) {
        int archiveYear = year == null ? Calendar.getInstance().get(Calendar.YEAR) : year;
        List<SafeTask> tasks = baseMapper.selectList(Wrappers.lambdaQuery());
        if (tasks.isEmpty()) {
            return false;
        }
        tasks = tasks.stream()
            .filter(item -> resolveArchiveYear(item) == archiveYear)
            .toList();
        if (tasks.isEmpty()) {
            return false;
        }
        List<Long> taskIds = tasks.stream().map(SafeTask::getId).filter(Objects::nonNull).toList();
        List<SafeTaskExecute> executes = safeTaskExecuteMapper.selectList(
            Wrappers.<SafeTaskExecute>lambdaQuery().in(SafeTaskExecute::getTaskId, taskIds)
        );

        List<SafeTaskHistory> taskHistories = tasks.stream().map(item -> {
            SafeTaskHistory history = MapstructUtils.convert(item, SafeTaskHistory.class);
            history.setYear(archiveYear);
            return history;
        }).toList();
        safeTaskHistoryMapper.insertBatch(taskHistories);

        if (!executes.isEmpty()) {
            List<SafeTaskExecuteHistory> executeHistories = executes.stream().map(item -> {
                SafeTaskExecuteHistory history = MapstructUtils.convert(item, SafeTaskExecuteHistory.class);
                history.setYear(archiveYear);
                return history;
            }).toList();
            safeTaskExecuteHistoryMapper.insertBatch(executeHistories);
        }

        for (SafeTask task : tasks) {
            migrateTaskFiles(task.getId(), task.getTemplateFileIds(), TASK_BUSINESS_TYPE, TASK_HISTORY_BUSINESS_TYPE);
        }
        for (SafeTaskExecute execute : executes) {
            migrateTaskFiles(execute.getId(), execute.getAttachmentFileIds(), TASK_EXECUTE_BUSINESS_TYPE, TASK_EXECUTE_HISTORY_BUSINESS_TYPE);
        }

        safeTaskExecuteMapper.delete(Wrappers.<SafeTaskExecute>lambdaQuery().in(SafeTaskExecute::getTaskId, taskIds));
        return baseMapper.deleteByIds(taskIds) > 0;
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
        clearTaskFiles(ids, TASK_BUSINESS_TYPE);
        List<SafeTaskExecute> executes = safeTaskExecuteMapper.selectList(
            Wrappers.<SafeTaskExecute>lambdaQuery().in(SafeTaskExecute::getTaskId, ids)
        );
        clearTaskFiles(executes.stream().map(SafeTaskExecute::getId).toList(), TASK_EXECUTE_BUSINESS_TYPE);
        safeTaskExecuteMapper.delete(Wrappers.<SafeTaskExecute>lambdaQuery().in(SafeTaskExecute::getTaskId, ids));
        return baseMapper.deleteByIds(ids) > 0;
    }

    private void bindTaskFiles(Long businessId, String fileIds, String businessType) {
        if (businessId == null) {
            return;
        }
        jdbcTemplate.update(
            "UPDATE sys_file SET business_type = NULL, business_id = NULL, position = NULL WHERE business_type = ? AND business_id = ?",
            businessType, businessId
        );
        for (Long fileId : parseFileIds(fileIds)) {
            jdbcTemplate.update(
                "UPDATE sys_file SET business_type = ?, business_id = ?, position = ? WHERE id = ?",
                businessType, businessId, TASK_FILE_POSITION, fileId
            );
        }
    }

    private void migrateTaskFiles(Long businessId, String fileIds, String sourceBusinessType, String targetBusinessType) {
        if (businessId == null) {
            return;
        }
        if (StringUtils.isNotBlank(fileIds)) {
            bindTaskFiles(businessId, fileIds, targetBusinessType);
            return;
        }
        jdbcTemplate.update(
            "UPDATE sys_file SET business_type = ?, position = ? WHERE business_type = ? AND business_id = ?",
            targetBusinessType, TASK_FILE_POSITION, sourceBusinessType, businessId
        );
    }

    private void clearTaskFiles(Collection<Long> businessIds, String businessType) {
        if (businessIds == null || businessIds.isEmpty()) {
            return;
        }
        String placeholders = businessIds.stream().map(id -> "?").collect(Collectors.joining(","));
        List<Object> params = new ArrayList<>();
        params.add(businessType);
        params.addAll(businessIds);
        jdbcTemplate.update(
            "UPDATE sys_file SET business_type = NULL, business_id = NULL, position = NULL WHERE business_type = ? AND business_id IN (" + placeholders + ")",
            params.toArray()
        );
    }

    private List<Long> parseFileIds(String rawIds) {
        if (StringUtils.isBlank(rawIds)) {
            return List.of();
        }
        List<Long> ids = new ArrayList<>();
        for (String segment : rawIds.split(",")) {
            if (StringUtils.isBlank(segment)) {
                continue;
            }
            try {
                ids.add(Long.parseLong(segment.trim()));
            } catch (NumberFormatException ignored) {
                // ignore illegal id
            }
        }
        return ids;
    }

    private int resolveArchiveYear(SafeTask task) {
        Calendar calendar = Calendar.getInstance();
        if (task != null && task.getLastExecuteTime() != null) {
            calendar.setTime(task.getLastExecuteTime());
            return calendar.get(Calendar.YEAR);
        }
        if (task != null && task.getCreateTime() != null) {
            calendar.setTime(task.getCreateTime());
            return calendar.get(Calendar.YEAR);
        }
        return calendar.get(Calendar.YEAR);
    }
}
