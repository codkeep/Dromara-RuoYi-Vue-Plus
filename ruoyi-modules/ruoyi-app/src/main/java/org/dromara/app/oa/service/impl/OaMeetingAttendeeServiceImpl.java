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
import org.dromara.app.oa.domain.bo.OaMeetingAttendeeBo;
import org.dromara.app.oa.domain.vo.OaMeetingAttendeeVo;
import org.dromara.app.oa.domain.OaMeetingAttendee;
import org.dromara.app.oa.mapper.OaMeetingAttendeeMapper;
import org.dromara.app.oa.service.IOaMeetingAttendeeService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 会议参会人员Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class OaMeetingAttendeeServiceImpl implements IOaMeetingAttendeeService {

    private final OaMeetingAttendeeMapper baseMapper;

    /**
     * 查询会议参会人员
     *
     * @param id 主键
     * @return 会议参会人员
     */
    @Override
    public OaMeetingAttendeeVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询会议参会人员列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 会议参会人员分页列表
     */
    @Override
    public TableDataInfo<OaMeetingAttendeeVo> queryPageList(OaMeetingAttendeeBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<OaMeetingAttendee> lqw = buildQueryWrapper(bo);
        Page<OaMeetingAttendeeVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的会议参会人员列表
     *
     * @param bo 查询条件
     * @return 会议参会人员列表
     */
    @Override
    public List<OaMeetingAttendeeVo> queryList(OaMeetingAttendeeBo bo) {
        LambdaQueryWrapper<OaMeetingAttendee> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<OaMeetingAttendee> buildQueryWrapper(OaMeetingAttendeeBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<OaMeetingAttendee> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(OaMeetingAttendee::getId);
        lqw.eq(bo.getMeetingId() != null, OaMeetingAttendee::getMeetingId, bo.getMeetingId());
        lqw.eq(bo.getUserId() != null, OaMeetingAttendee::getUserId, bo.getUserId());
        lqw.eq(bo.getReplyStatus() != null, OaMeetingAttendee::getReplyStatus, bo.getReplyStatus());
        lqw.eq(bo.getReplyTime() != null, OaMeetingAttendee::getReplyTime, bo.getReplyTime());
        lqw.eq(StringUtils.isNotBlank(bo.getRejectReason()), OaMeetingAttendee::getRejectReason, bo.getRejectReason());
        return lqw;
    }

    /**
     * 新增会议参会人员
     *
     * @param bo 会议参会人员
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(OaMeetingAttendeeBo bo) {
        OaMeetingAttendee add = MapstructUtils.convert(bo, OaMeetingAttendee.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改会议参会人员
     *
     * @param bo 会议参会人员
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(OaMeetingAttendeeBo bo) {
        OaMeetingAttendee update = MapstructUtils.convert(bo, OaMeetingAttendee.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(OaMeetingAttendee entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除会议参会人员信息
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
