package org.dromara.system.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.domain.OaMeeting;
import org.dromara.system.domain.OaMeetingAttendee;
import org.dromara.system.domain.bo.OaMeetingBo;
import org.dromara.system.domain.vo.OaMeetingAttendeeVo;
import org.dromara.system.domain.vo.OaMeetingVo;
import org.dromara.system.mapper.OaMeetingAttendeeMapper;
import org.dromara.system.mapper.OaMeetingMapper;
import org.dromara.system.service.IOaMeetingService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * 会议管理服务实现
 */
@Service
@RequiredArgsConstructor
public class OaMeetingServiceImpl implements IOaMeetingService {

    private static final int STATUS_PENDING = 1;
    private static final int STATUS_RUNNING = 2;
    private static final int STATUS_FINISHED = 3;
    private static final int STATUS_CANCELLED = 4;

    private static final int REPLY_PENDING = 1;
    private static final int REPLY_AGREED = 2;
    private static final int REPLY_REJECTED = 3;

    private final OaMeetingMapper baseMapper;
    private final OaMeetingAttendeeMapper attendeeMapper;

    @Override
    public TableDataInfo<OaMeetingVo> queryPageList(OaMeetingBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<OaMeeting> lqw = buildQueryWrapper(bo);
        Page<OaMeetingVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        fillMeetingStats(result.getRecords());
        result.getRecords().forEach(this::refreshMeetingStatus);
        return TableDataInfo.build(result);
    }

    @Override
    public OaMeetingVo queryById(Long id) {
        OaMeetingVo meeting = baseMapper.selectVoById(id);
        if (meeting == null) {
            return null;
        }
        List<OaMeetingAttendeeVo> attendees = attendeeMapper.selectVoList(
            new LambdaQueryWrapper<OaMeetingAttendee>()
                .eq(OaMeetingAttendee::getMeetingId, id)
                .orderByAsc(OaMeetingAttendee::getId)
        );
        meeting.setAttendees(attendees);
        meeting.setAttendeeUserIds(attendees.stream().map(OaMeetingAttendeeVo::getUserId).toList());
        fillMeetingStats(List.of(meeting));
        refreshMeetingStatus(meeting);
        return meeting;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long insertByBo(OaMeetingBo bo) {
        Long currentUserId = currentUserId();
        Date now = new Date();

        OaMeeting add = MapstructUtils.convert(bo, OaMeeting.class);
        add.setOrganizerUserId(Objects.requireNonNullElse(bo.getOrganizerUserId(), currentUserId));
        add.setMeetingStatus(resolveMeetingStatus(add.getMeetingStartTime(), add.getEstimatedDurationMinutes(), STATUS_PENDING));
        add.setState(1);
        add.setVersion(1L);
        add.setCreateUser(currentUserId);
        add.setCreateTime(now);
        add.setUpdateUser(currentUserId);
        add.setUpdateTime(now);

        if (baseMapper.insert(add) <= 0) {
            throw new ServiceException("新增会议失败");
        }
        saveAttendees(add.getId(), bo.getAttendeeUserIds(), currentUserId, now);
        return add.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean updateByBo(OaMeetingBo bo) {
        OaMeeting oldMeeting = baseMapper.selectById(bo.getId());
        if (oldMeeting == null) {
            throw new ServiceException("会议不存在");
        }

        Long currentUserId = currentUserId();
        Date now = new Date();

        OaMeeting update = MapstructUtils.convert(bo, OaMeeting.class);
        update.setOrganizerUserId(Objects.requireNonNullElse(bo.getOrganizerUserId(), oldMeeting.getOrganizerUserId()));
        update.setMeetingStatus(resolveMeetingStatus(update.getMeetingStartTime(), update.getEstimatedDurationMinutes(),
            Objects.requireNonNullElse(oldMeeting.getMeetingStatus(), STATUS_PENDING)));
        update.setState(1);
        update.setVersion(oldMeeting.getVersion());
        update.setUpdateUser(currentUserId);
        update.setUpdateTime(now);

        boolean updated = baseMapper.updateById(update) > 0;
        if (!updated) {
            throw new ServiceException("修改会议失败");
        }

        attendeeMapper.delete(new LambdaQueryWrapper<OaMeetingAttendee>().eq(OaMeetingAttendee::getMeetingId, bo.getId()));
        saveAttendees(bo.getId(), bo.getAttendeeUserIds(), currentUserId, now);
        return true;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean deleteWithValidByIds(List<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return false;
        }
        attendeeMapper.delete(new LambdaQueryWrapper<OaMeetingAttendee>().in(OaMeetingAttendee::getMeetingId, ids));
        return baseMapper.deleteByIds(ids) > 0;
    }

    private LambdaQueryWrapper<OaMeeting> buildQueryWrapper(OaMeetingBo bo) {
        LambdaQueryWrapper<OaMeeting> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getMeetingSubject()), OaMeeting::getMeetingSubject, bo.getMeetingSubject());
        lqw.orderByDesc(OaMeeting::getMeetingStartTime);
        lqw.orderByDesc(OaMeeting::getId);
        return lqw;
    }

    private void fillMeetingStats(List<OaMeetingVo> meetings) {
        if (CollUtil.isEmpty(meetings)) {
            return;
        }
        List<Long> meetingIds = meetings.stream().map(OaMeetingVo::getId).filter(Objects::nonNull).toList();
        if (CollUtil.isEmpty(meetingIds)) {
            return;
        }

        List<OaMeetingAttendee> attendees = attendeeMapper.selectList(
            new LambdaQueryWrapper<OaMeetingAttendee>()
                .in(OaMeetingAttendee::getMeetingId, meetingIds)
        );
        Map<Long, List<OaMeetingAttendee>> attendeeMap = attendees.stream()
            .collect(Collectors.groupingBy(OaMeetingAttendee::getMeetingId));

        for (OaMeetingVo meeting : meetings) {
            List<OaMeetingAttendee> currentAttendees = attendeeMap.getOrDefault(meeting.getId(), List.of());
            meeting.setAttendeeCount(currentAttendees.size());
            meeting.setPendingCount(countReplyStatus(currentAttendees, REPLY_PENDING));
            meeting.setAgreedCount(countReplyStatus(currentAttendees, REPLY_AGREED));
            meeting.setRejectedCount(countReplyStatus(currentAttendees, REPLY_REJECTED));
            if (meeting.getAttendeeUserIds() == null) {
                meeting.setAttendeeUserIds(currentAttendees.stream().map(OaMeetingAttendee::getUserId).toList());
            }
        }
    }

    private int countReplyStatus(List<OaMeetingAttendee> attendees, int replyStatus) {
        return (int) attendees.stream()
            .filter(item -> Objects.equals(item.getReplyStatus(), replyStatus))
            .count();
    }

    private void saveAttendees(Long meetingId, List<Long> attendeeUserIds, Long currentUserId, Date now) {
        if (meetingId == null || CollUtil.isEmpty(attendeeUserIds)) {
            return;
        }
        Set<Long> distinctUserIds = new LinkedHashSet<>(attendeeUserIds);
        List<OaMeetingAttendee> attendees = new ArrayList<>(distinctUserIds.size());
        for (Long userId : distinctUserIds) {
            if (userId == null) {
                continue;
            }
            OaMeetingAttendee attendee = new OaMeetingAttendee();
            attendee.setMeetingId(meetingId);
            attendee.setUserId(userId);
            attendee.setReplyStatus(REPLY_PENDING);
            attendee.setState(1);
            attendee.setVersion(1L);
            attendee.setCreateUser(currentUserId);
            attendee.setCreateTime(now);
            attendee.setUpdateUser(currentUserId);
            attendee.setUpdateTime(now);
            attendees.add(attendee);
        }
        if (CollUtil.isNotEmpty(attendees)) {
            attendeeMapper.insertBatch(attendees);
        }
    }

    private void refreshMeetingStatus(OaMeetingVo meeting) {
        if (meeting == null) {
            return;
        }
        meeting.setMeetingStatus(resolveMeetingStatus(
            meeting.getMeetingStartTime(),
            meeting.getEstimatedDurationMinutes(),
            meeting.getMeetingStatus()
        ));
    }

    private int resolveMeetingStatus(Date meetingStartTime, Integer estimatedDurationMinutes, Integer currentStatus) {
        if (Objects.equals(currentStatus, STATUS_CANCELLED)) {
            return STATUS_CANCELLED;
        }
        if (meetingStartTime == null) {
            return Objects.requireNonNullElse(currentStatus, STATUS_PENDING);
        }
        long now = System.currentTimeMillis();
        long startTime = meetingStartTime.getTime();
        int durationMinutes = Objects.requireNonNullElse(estimatedDurationMinutes, 60);
        long endTime = startTime + durationMinutes * 60_000L;
        if (now < startTime) {
            return STATUS_PENDING;
        }
        if (now <= endTime) {
            return STATUS_RUNNING;
        }
        return STATUS_FINISHED;
    }

    private Long currentUserId() {
        return Objects.requireNonNullElse(LoginHelper.getUserId(), -1L);
    }

}
