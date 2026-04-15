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
import org.dromara.app.safe.domain.bo.SafeTaskExecuteBo;
import org.dromara.app.safe.domain.vo.SafeTaskExecuteVo;
import org.dromara.app.safe.domain.SafeTaskExecute;
import org.dromara.app.safe.mapper.SafeTaskExecuteMapper;
import org.dromara.app.safe.service.ISafeTaskExecuteService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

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

    private final SafeTaskExecuteMapper baseMapper;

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
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<SafeTaskExecute> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(SafeTaskExecute::getId);
        lqw.eq(bo.getTaskId() != null, SafeTaskExecute::getTaskId, bo.getTaskId());
        lqw.eq(bo.getExecutorUserId() != null, SafeTaskExecute::getExecutorUserId, bo.getExecutorUserId());
        lqw.eq(bo.getExecuteTime() != null, SafeTaskExecute::getExecuteTime, bo.getExecuteTime());
        lqw.eq(StringUtils.isNotBlank(bo.getExecuteContent()), SafeTaskExecute::getExecuteContent, bo.getExecuteContent());
        lqw.eq(bo.getRecordStatus() != null, SafeTaskExecute::getRecordStatus, bo.getRecordStatus());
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
        return baseMapper.updateById(update) > 0;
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
        return baseMapper.deleteByIds(ids) > 0;
    }
}
