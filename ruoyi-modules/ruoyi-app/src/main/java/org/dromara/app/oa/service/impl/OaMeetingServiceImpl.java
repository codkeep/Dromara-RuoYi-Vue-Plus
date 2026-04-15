package org.dromara.app.oa.service.impl;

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
import org.dromara.app.oa.domain.bo.OaMeetingBo;
import org.dromara.app.oa.domain.vo.OaMeetingVo;
import org.dromara.app.oa.domain.OaMeeting;
import org.dromara.app.oa.mapper.OaMeetingMapper;
import org.dromara.app.oa.service.IOaMeetingService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 会议预约Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class OaMeetingServiceImpl implements IOaMeetingService {

    private final OaMeetingMapper baseMapper;

    /**
     * 查询会议预约
     *
     * @param id 主键
     * @return 会议预约
     */
    @Override
    public OaMeetingVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询会议预约列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 会议预约分页列表
     */
    @Override
    public TableDataInfo<OaMeetingVo> queryPageList(OaMeetingBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<OaMeeting> lqw = buildQueryWrapper(bo);
        Page<OaMeetingVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的会议预约列表
     *
     * @param bo 查询条件
     * @return 会议预约列表
     */
    @Override
    public List<OaMeetingVo> queryList(OaMeetingBo bo) {
        LambdaQueryWrapper<OaMeeting> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<OaMeeting> buildQueryWrapper(OaMeetingBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<OaMeeting> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(OaMeeting::getId);
        lqw.eq(StringUtils.isNotBlank(bo.getMeetingSubject()), OaMeeting::getMeetingSubject, bo.getMeetingSubject());
        lqw.eq(StringUtils.isNotBlank(bo.getMeetingIntro()), OaMeeting::getMeetingIntro, bo.getMeetingIntro());
        lqw.eq(StringUtils.isNotBlank(bo.getMeetingLocation()), OaMeeting::getMeetingLocation, bo.getMeetingLocation());
        lqw.eq(bo.getEstimatedDurationMinutes() != null, OaMeeting::getEstimatedDurationMinutes, bo.getEstimatedDurationMinutes());
        lqw.eq(bo.getMeetingStartTime() != null, OaMeeting::getMeetingStartTime, bo.getMeetingStartTime());
        lqw.eq(bo.getRemindBeforeMinutes() != null, OaMeeting::getRemindBeforeMinutes, bo.getRemindBeforeMinutes());
        lqw.eq(bo.getOrganizerUserId() != null, OaMeeting::getOrganizerUserId, bo.getOrganizerUserId());
        lqw.eq(bo.getMeetingStatus() != null, OaMeeting::getMeetingStatus, bo.getMeetingStatus());
        return lqw;
    }

    /**
     * 新增会议预约
     *
     * @param bo 会议预约
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(OaMeetingBo bo) {
        OaMeeting add = MapstructUtils.convert(bo, OaMeeting.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改会议预约
     *
     * @param bo 会议预约
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(OaMeetingBo bo) {
        OaMeeting update = MapstructUtils.convert(bo, OaMeeting.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(OaMeeting entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除会议预约信息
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
