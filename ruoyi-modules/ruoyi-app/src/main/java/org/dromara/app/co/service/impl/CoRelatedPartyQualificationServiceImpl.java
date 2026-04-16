package org.dromara.app.co.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.hutool.core.bean.BeanUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.app.co.domain.CoRelatedPartyQualification;
import org.dromara.app.co.domain.bo.CoRelatedPartyQualificationBo;
import org.dromara.app.co.domain.vo.CoRelatedPartyQualificationVo;
import org.dromara.app.co.mapper.CoRelatedPartyQualificationMapper;
import org.dromara.app.co.service.ICoRelatedPartyQualificationService;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Date;
import java.util.List;

/**
 * 相关方资质证书 Service 实现
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class CoRelatedPartyQualificationServiceImpl implements ICoRelatedPartyQualificationService {

    private static final String QUALIFICATION_BUSINESS_TYPE = "co_related_party_qualification";
    private static final int QUALIFICATION_ATTACHMENT_POSITION = 1;

    private final CoRelatedPartyQualificationMapper baseMapper;
    private final JdbcTemplate jdbcTemplate;

    @Override
    public CoRelatedPartyQualificationVo queryById(Long id) {
        return baseMapper.selectVoById(id);
    }

    @Override
    public TableDataInfo<CoRelatedPartyQualificationVo> queryPageList(CoRelatedPartyQualificationBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<CoRelatedPartyQualification> lqw = buildQueryWrapper(bo);
        Page<CoRelatedPartyQualificationVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    @Override
    public List<CoRelatedPartyQualificationVo> queryList(CoRelatedPartyQualificationBo bo) {
        return baseMapper.selectVoList(buildQueryWrapper(bo));
    }

    private LambdaQueryWrapper<CoRelatedPartyQualification> buildQueryWrapper(CoRelatedPartyQualificationBo bo) {
        LambdaQueryWrapper<CoRelatedPartyQualification> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getRelatedPartyId() != null, CoRelatedPartyQualification::getRelatedPartyId, bo.getRelatedPartyId());
        lqw.like(StringUtils.isNotBlank(bo.getQualificationName()), CoRelatedPartyQualification::getQualificationName, bo.getQualificationName());
        lqw.eq(StringUtils.isNotBlank(bo.getCertificateNumber()), CoRelatedPartyQualification::getCertificateNumber, bo.getCertificateNumber());
        lqw.eq(bo.getQualificationTypeId() != null, CoRelatedPartyQualification::getQualificationTypeId, bo.getQualificationTypeId());
        lqw.eq(bo.getCertificateStatusId() != null, CoRelatedPartyQualification::getCertificateStatusId, bo.getCertificateStatusId());
        lqw.orderByDesc(CoRelatedPartyQualification::getUpdateTime).orderByDesc(CoRelatedPartyQualification::getId);
        return lqw;
    }

    @Override
    public Boolean insertByBo(CoRelatedPartyQualificationBo bo) {
        CoRelatedPartyQualification add = BeanUtil.toBean(bo, CoRelatedPartyQualification.class);
        normalizeValidity(add);
        if (add.getCertificateStatusId() == null) {
            add.setCertificateStatusId(1L);
        }
        boolean ok = baseMapper.insert(add) > 0;
        if (ok) {
            bo.setId(add.getId());
            bindQualificationAttachment(add.getId(), bo.getAttachmentOssId());
        }
        return ok;
    }

    @Override
    public Boolean updateByBo(CoRelatedPartyQualificationBo bo) {
        CoRelatedPartyQualification up = BeanUtil.toBean(bo, CoRelatedPartyQualification.class);
        normalizeValidity(up);
        boolean updated = baseMapper.updateById(up) > 0;
        if (updated) {
            bindQualificationAttachment(bo.getId(), bo.getAttachmentOssId());
        }
        return updated;
    }

    private void normalizeValidity(CoRelatedPartyQualification e) {
        if (e.getValidityMode() == null) {
            throw new ServiceException("有效期方式不能为空");
        }
        if (e.getIssueDate() == null) {
            throw new ServiceException("颁发日期不能为空");
        }
        if (e.getValidityMode() != null && e.getValidityMode() == 2) {
            e.setExpiryDate(null);
        }
        if (e.getValidityMode() == 1) {
            if (e.getExpiryDate() == null) {
                throw new ServiceException("时间有效模式下，有效期至不能为空");
            }
            Date issueDate = e.getIssueDate();
            Date expiryDate = e.getExpiryDate();
            if (issueDate != null && expiryDate.before(issueDate)) {
                throw new ServiceException("有效期至不能早于颁发日期");
            }
        }
        if (e.getValidStartDate() == null && e.getIssueDate() != null) {
            e.setValidStartDate(e.getIssueDate());
        }
        if (StringUtils.isNotBlank(e.getAttachmentOssId())) {
            e.setAttachmentOssId(e.getAttachmentOssId().trim());
        }
        if (StringUtils.isNotBlank(e.getRemark())) {
            e.setRemark(e.getRemark().trim());
        }
    }

    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        clearQualificationAttachments(ids);
        return baseMapper.deleteByIds(ids) > 0;
    }

    private void bindQualificationAttachment(Long qualificationId, String attachmentOssId) {
        if (qualificationId == null) {
            return;
        }
        jdbcTemplate.update(
            "UPDATE sys_file SET business_type = NULL, business_id = NULL, position = NULL WHERE business_type = ? AND business_id = ?",
            QUALIFICATION_BUSINESS_TYPE, qualificationId
        );
        for (Long fileId : parseFileIds(attachmentOssId)) {
            jdbcTemplate.update(
                "UPDATE sys_file SET business_type = ?, business_id = ?, position = ? WHERE id = ?",
                QUALIFICATION_BUSINESS_TYPE, qualificationId, QUALIFICATION_ATTACHMENT_POSITION, fileId
            );
        }
    }

    private void clearQualificationAttachments(Collection<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            return;
        }
        String placeholders = ids.stream().map(id -> "?").reduce((a, b) -> a + "," + b).orElse("");
        List<Object> params = new java.util.ArrayList<>();
        params.add(QUALIFICATION_BUSINESS_TYPE);
        params.addAll(ids);
        jdbcTemplate.update(
            "UPDATE sys_file SET business_type = NULL, business_id = NULL, position = NULL WHERE business_type = ? AND business_id IN (" + placeholders + ")",
            params.toArray()
        );
    }

    private List<Long> parseFileIds(String rawIds) {
        if (StringUtils.isBlank(rawIds)) {
            return List.of();
        }
        List<Long> ids = new java.util.ArrayList<>();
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
