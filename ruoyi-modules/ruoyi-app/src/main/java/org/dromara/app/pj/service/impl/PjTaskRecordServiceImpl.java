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
import org.dromara.app.pj.domain.bo.PjTaskRecordBo;
import org.dromara.app.pj.domain.vo.PjTaskRecordVo;
import org.dromara.app.pj.domain.PjTaskRecord;
import org.dromara.app.pj.mapper.PjTaskRecordMapper;
import org.dromara.app.pj.service.IPjTaskRecordService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 任务处理记录Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class PjTaskRecordServiceImpl implements IPjTaskRecordService {

    private final PjTaskRecordMapper baseMapper;

    /**
     * 查询任务处理记录
     *
     * @param id 主键
     * @return 任务处理记录
     */
    @Override
    public PjTaskRecordVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询任务处理记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 任务处理记录分页列表
     */
    @Override
    public TableDataInfo<PjTaskRecordVo> queryPageList(PjTaskRecordBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PjTaskRecord> lqw = buildQueryWrapper(bo);
        Page<PjTaskRecordVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的任务处理记录列表
     *
     * @param bo 查询条件
     * @return 任务处理记录列表
     */
    @Override
    public List<PjTaskRecordVo> queryList(PjTaskRecordBo bo) {
        LambdaQueryWrapper<PjTaskRecord> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<PjTaskRecord> buildQueryWrapper(PjTaskRecordBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PjTaskRecord> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(PjTaskRecord::getId);
        lqw.eq(bo.getTaskId() != null, PjTaskRecord::getTaskId, bo.getTaskId());
        lqw.eq(bo.getHandleType() != null, PjTaskRecord::getHandleType, bo.getHandleType());
        lqw.eq(bo.getHandleUserId() != null, PjTaskRecord::getHandleUserId, bo.getHandleUserId());
        lqw.eq(bo.getHandleTime() != null, PjTaskRecord::getHandleTime, bo.getHandleTime());
        lqw.eq(StringUtils.isNotBlank(bo.getHandleDesc()), PjTaskRecord::getHandleDesc, bo.getHandleDesc());
        lqw.eq(bo.getNextRemindTime() != null, PjTaskRecord::getNextRemindTime, bo.getNextRemindTime());
        lqw.eq(bo.getIsCycleEnd() != null, PjTaskRecord::getIsCycleEnd, bo.getIsCycleEnd());
        return lqw;
    }

    /**
     * 新增任务处理记录
     *
     * @param bo 任务处理记录
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(PjTaskRecordBo bo) {
        PjTaskRecord add = MapstructUtils.convert(bo, PjTaskRecord.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改任务处理记录
     *
     * @param bo 任务处理记录
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(PjTaskRecordBo bo) {
        PjTaskRecord update = MapstructUtils.convert(bo, PjTaskRecord.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PjTaskRecord entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除任务处理记录信息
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
