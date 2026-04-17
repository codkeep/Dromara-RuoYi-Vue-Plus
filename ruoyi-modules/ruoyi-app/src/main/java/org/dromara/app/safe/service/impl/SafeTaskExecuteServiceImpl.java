package org.dromara.app.safe.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.app.safe.domain.SafeTaskExecute;
import org.dromara.app.safe.domain.SafeTaskExecuteHistory;
import org.dromara.app.safe.domain.bo.SafeTaskExecuteBo;
import org.dromara.app.safe.domain.vo.SafeTaskExecuteHistoryVo;
import org.dromara.app.safe.domain.vo.SafeTaskExecuteVo;
import org.dromara.app.safe.mapper.SafeTaskExecuteHistoryMapper;
import org.dromara.app.safe.mapper.SafeTaskExecuteMapper;
import org.dromara.app.safe.service.ISafeTaskExecuteService;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 安全任务执行记录Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class SafeTaskExecuteServiceImpl implements ISafeTaskExecuteService {

    private static final String TASK_EXECUTE_BUSINESS_TYPE = "safe_task_execute";
    private static final Integer TASK_FILE_POSITION = 1;

    private final SafeTaskExecuteMapper baseMapper;
    private final SafeTaskExecuteHistoryMapper safeTaskExecuteHistoryMapper;
    private final JdbcTemplate jdbcTemplate;

    /**
     * 查询安全任务执行记录
     *
     * @param id 主键
     * @return 安全任务执行记录
     */
    @Override
    public SafeTaskExecuteVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询安全任务执行记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 安全任务执行记录分页列表
     */
    @Override
    public TableDataInfo<SafeTaskExecuteVo> queryPageList(SafeTaskExecuteBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<SafeTaskExecute> lqw = buildQueryWrapper(bo);
        Page<SafeTaskExecuteVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    @Override
    public TableDataInfo<SafeTaskExecuteHistoryVo> queryHistoryPageList(SafeTaskExecuteBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<SafeTaskExecuteHistory> lqw = buildHistoryQueryWrapper(bo);
        Page<SafeTaskExecuteHistoryVo> result = safeTaskExecuteHistoryMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的安全任务执行记录列表
     *
     * @param bo 查询条件
     * @return 安全任务执行记录列表
     */
    @Override
    public List<SafeTaskExecuteVo> queryList(SafeTaskExecuteBo bo) {
        LambdaQueryWrapper<SafeTaskExecute> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<SafeTaskExecute> buildQueryWrapper(SafeTaskExecuteBo bo) {
        LambdaQueryWrapper<SafeTaskExecute> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(SafeTaskExecute::getId);
        lqw.eq(bo.getTaskId() != null, SafeTaskExecute::getTaskId, bo.getTaskId());
        lqw.eq(bo.getExecutorUserId() != null, SafeTaskExecute::getExecutorUserId, bo.getExecutorUserId());
        lqw.eq(bo.getExecuteTime() != null, SafeTaskExecute::getExecuteTime, bo.getExecuteTime());
        lqw.eq(StringUtils.isNotBlank(bo.getExecuteContent()), SafeTaskExecute::getExecuteContent, bo.getExecuteContent());
        lqw.eq(bo.getRecordStatus() != null, SafeTaskExecute::getRecordStatus, bo.getRecordStatus());
        return lqw;
    }

    private LambdaQueryWrapper<SafeTaskExecuteHistory> buildHistoryQueryWrapper(SafeTaskExecuteBo bo) {
        LambdaQueryWrapper<SafeTaskExecuteHistory> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(SafeTaskExecuteHistory::getId);
        lqw.eq(bo.getTaskId() != null, SafeTaskExecuteHistory::getTaskId, bo.getTaskId());
        lqw.eq(bo.getExecutorUserId() != null, SafeTaskExecuteHistory::getExecutorUserId, bo.getExecutorUserId());
        lqw.eq(bo.getExecuteTime() != null, SafeTaskExecuteHistory::getExecuteTime, bo.getExecuteTime());
        lqw.eq(StringUtils.isNotBlank(bo.getExecuteContent()), SafeTaskExecuteHistory::getExecuteContent, bo.getExecuteContent());
        lqw.eq(bo.getRecordStatus() != null, SafeTaskExecuteHistory::getRecordStatus, bo.getRecordStatus());
        return lqw;
    }

    /**
     * 新增安全任务执行记录
     *
     * @param bo 安全任务执行记录
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(SafeTaskExecuteBo bo) {
        SafeTaskExecute add = MapstructUtils.convert(bo, SafeTaskExecute.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
            bindExecuteFiles(add.getId(), bo.getAttachmentFileIds());
        }
        return flag;
    }

    /**
     * 修改安全任务执行记录
     *
     * @param bo 安全任务执行记录
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(SafeTaskExecuteBo bo) {
        SafeTaskExecute update = MapstructUtils.convert(bo, SafeTaskExecute.class);
        validEntityBeforeSave(update);
        boolean success = baseMapper.updateById(update) > 0;
        if (success) {
            bindExecuteFiles(update.getId(), bo.getAttachmentFileIds());
        }
        return success;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(SafeTaskExecute entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除安全任务执行记录信息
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
        clearExecuteFiles(ids);
        return baseMapper.deleteByIds(ids) > 0;
    }

    private void bindExecuteFiles(Long businessId, String fileIds) {
        if (businessId == null) {
            return;
        }
        jdbcTemplate.update(
            "UPDATE sys_file SET business_type = NULL, business_id = NULL, position = NULL WHERE business_type = ? AND business_id = ?",
            TASK_EXECUTE_BUSINESS_TYPE, businessId
        );
        for (Long fileId : parseFileIds(fileIds)) {
            jdbcTemplate.update(
                "UPDATE sys_file SET business_type = ?, business_id = ?, position = ? WHERE id = ?",
                TASK_EXECUTE_BUSINESS_TYPE, businessId, TASK_FILE_POSITION, fileId
            );
        }
    }

    private void clearExecuteFiles(Collection<Long> businessIds) {
        if (businessIds == null || businessIds.isEmpty()) {
            return;
        }
        String placeholders = businessIds.stream().map(id -> "?").collect(Collectors.joining(","));
        List<Object> params = new ArrayList<>();
        params.add(TASK_EXECUTE_BUSINESS_TYPE);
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
}
