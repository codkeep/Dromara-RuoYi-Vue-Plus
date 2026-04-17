package org.dromara.app.co.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.app.co.domain.CoContract;
import org.dromara.app.co.domain.CoContractPaymentRecord;
import org.dromara.app.co.domain.bo.CoContractBo;
import org.dromara.app.co.domain.vo.CoContractStatsVo;
import org.dromara.app.co.domain.vo.CoContractVo;
import org.dromara.app.co.domain.vo.CoRelatedPartyVo;
import org.dromara.app.co.mapper.CoContractMapper;
import org.dromara.app.co.mapper.CoContractPaymentRecordMapper;
import org.dromara.app.co.mapper.CoRelatedPartyMapper;
import org.dromara.app.co.service.ICoContractService;
import org.dromara.app.pj.domain.vo.PjProjectVo;
import org.dromara.app.pj.mapper.PjProjectMapper;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 公司合同Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class CoContractServiceImpl implements ICoContractService {

    private static final String CONTRACT_BUSINESS_TYPE = "co_contract";
    private static final int CONTRACT_FILE_POSITION = 1;

    private final CoContractMapper baseMapper;
    private final CoContractPaymentRecordMapper coContractPaymentRecordMapper;
    private final CoRelatedPartyMapper coRelatedPartyMapper;
    private final PjProjectMapper pjProjectMapper;
    private final JdbcTemplate jdbcTemplate;

    /**
     * 查询公司合同
     *
     * @param id 主键
     * @return 公司合同
     */
    @Override
    public CoContractVo queryById(Long id) {
        CoContractVo vo = baseMapper.selectVoById(id);
        if (vo == null) {
            return null;
        }
        List<CoContractVo> list = new ArrayList<>();
        list.add(vo);
        enrichContracts(list);
        return list.get(0);
    }

    /**
     * 分页查询公司合同列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 公司合同分页列表
     */
    @Override
    public TableDataInfo<CoContractVo> queryPageList(CoContractBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<CoContract> lqw = buildQueryWrapper(bo);
        Page<CoContractVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        enrichContracts(result.getRecords());
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的公司合同列表
     *
     * @param bo 查询条件
     * @return 公司合同列表
     */
    @Override
    public List<CoContractVo> queryList(CoContractBo bo) {
        LambdaQueryWrapper<CoContract> lqw = buildQueryWrapper(bo);
        List<CoContractVo> list = baseMapper.selectVoList(lqw);
        enrichContracts(list);
        return list;
    }

    @Override
    public CoContractStatsVo queryStats(CoContractBo bo) {
        List<CoContract> contracts = baseMapper.selectList(buildQueryWrapper(bo));
        CoContractStatsVo stats = new CoContractStatsVo();
        stats.setTotalCount((long) contracts.size());
        stats.setContractAmountTotal(BigDecimal.ZERO);
        stats.setReceivableAmountTotal(BigDecimal.ZERO);
        stats.setPayableAmountTotal(BigDecimal.ZERO);
        stats.setBondAmountTotal(BigDecimal.ZERO);
        if (contracts.isEmpty()) {
            return stats;
        }
        Map<Long, PaymentSummary> paymentSummaryMap = buildPaymentSummaryMap(
            contracts.stream().map(CoContract::getId).collect(Collectors.toSet())
        );
        for (CoContract contract : contracts) {
            BigDecimal contractAmount = zeroIfNull(contract.getContractAmount());
            BigDecimal performanceBondAmount = zeroIfNull(contract.getPerformanceBondAmount());
            BigDecimal tailAmount = zeroIfNull(contract.getTailAmount());
            PaymentSummary paymentSummary = paymentSummaryMap.getOrDefault(contract.getId(), PaymentSummary.empty());
            stats.setContractAmountTotal(stats.getContractAmountTotal().add(contractAmount));
            stats.setReceivableAmountTotal(stats.getReceivableAmountTotal().add(nonNegative(contractAmount.subtract(paymentSummary.receivedAmount))));
            stats.setPayableAmountTotal(stats.getPayableAmountTotal().add(nonNegative(contractAmount.subtract(paymentSummary.paidAmount))));
            stats.setBondAmountTotal(stats.getBondAmountTotal().add(performanceBondAmount).add(tailAmount));
        }
        return stats;
    }

    private LambdaQueryWrapper<CoContract> buildQueryWrapper(CoContractBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<CoContract> lqw = Wrappers.lambdaQuery();
        lqw.orderByDesc(CoContract::getSignDate).orderByDesc(CoContract::getId);
        lqw.eq(bo.getContractCategory() != null, CoContract::getContractCategory, bo.getContractCategory());
        lqw.eq(bo.getContractStatus() != null, CoContract::getContractStatus, bo.getContractStatus());
        lqw.and(StringUtils.isNotBlank(bo.getKeyword()), w -> w
            .like(CoContract::getContractName, bo.getKeyword())
            .or()
            .like(CoContract::getContractCode, bo.getKeyword()));
        lqw.like(StringUtils.isNotBlank(bo.getContractName()), CoContract::getContractName, bo.getContractName());
        lqw.eq(StringUtils.isNotBlank(bo.getContractCode()), CoContract::getContractCode, bo.getContractCode());
        lqw.eq(bo.getProjectId() != null, CoContract::getProjectId, bo.getProjectId());
        lqw.eq(bo.getSettlementId() != null, CoContract::getSettlementId, bo.getSettlementId());
        lqw.eq(bo.getContractTypeId() != null, CoContract::getContractTypeId, bo.getContractTypeId());
        lqw.eq(bo.getContractAmount() != null, CoContract::getContractAmount, bo.getContractAmount());
        lqw.eq(bo.getPerformanceBondAmount() != null, CoContract::getPerformanceBondAmount, bo.getPerformanceBondAmount());
        lqw.eq(bo.getTailAmount() != null, CoContract::getTailAmount, bo.getTailAmount());
        lqw.eq(bo.getTailRatio() != null, CoContract::getTailRatio, bo.getTailRatio());
        lqw.eq(bo.getOwnerPartyId() != null, CoContract::getOwnerPartyId, bo.getOwnerPartyId());
        lqw.eq(StringUtils.isNotBlank(bo.getOwnerContactPerson()), CoContract::getOwnerContactPerson, bo.getOwnerContactPerson());
        lqw.eq(StringUtils.isNotBlank(bo.getOwnerContactPhone()), CoContract::getOwnerContactPhone, bo.getOwnerContactPhone());
        lqw.eq(bo.getPartyBId() != null, CoContract::getPartyBId, bo.getPartyBId());
        lqw.eq(bo.getQualificationPartyId() != null, CoContract::getQualificationPartyId, bo.getQualificationPartyId());
        lqw.eq(bo.getProjectManagerId() != null, CoContract::getProjectManagerId, bo.getProjectManagerId());
        lqw.eq(bo.getSignDate() != null, CoContract::getSignDate, bo.getSignDate());
        applySignDateRangeFilter(lqw, params);
        if (bo.getRelatedPartyId() != null) {
            Long pid = bo.getRelatedPartyId();
            lqw.and(w -> w.eq(CoContract::getOwnerPartyId, pid)
                .or().eq(CoContract::getPartyBId, pid)
                .or().eq(CoContract::getQualificationPartyId, pid));
        }
        return lqw;
    }

    /**
     * 新增公司合同
     *
     * @param bo 公司合同
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(CoContractBo bo) {
        CoContract add = MapstructUtils.convert(bo, CoContract.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
            bindContractFiles(add.getId(), bo.getAttachmentOssIds());
        }
        return flag;
    }

    /**
     * 修改公司合同
     *
     * @param bo 公司合同
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(CoContractBo bo) {
        CoContract update = MapstructUtils.convert(bo, CoContract.class);
        validEntityBeforeSave(update);
        boolean updated = baseMapper.updateById(update) > 0;
        if (updated) {
            bindContractFiles(bo.getId(), bo.getAttachmentOssIds());
        }
        return updated;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(CoContract entity) {
        entity.setContractName(StringUtils.trim(entity.getContractName()));
        entity.setContractCode(StringUtils.trim(entity.getContractCode()));
        entity.setOwnerContactPerson(StringUtils.trim(entity.getOwnerContactPerson()));
        entity.setOwnerContactPhone(StringUtils.trim(entity.getOwnerContactPhone()));
        entity.setRemark(StringUtils.trim(entity.getRemark()));
        entity.setContractStatus(entity.getContractStatus() == null ? 1L : entity.getContractStatus());
        entity.setContractAmount(zeroIfNull(entity.getContractAmount()));
        entity.setPerformanceBondAmount(zeroIfNull(entity.getPerformanceBondAmount()));
        entity.setTailAmount(zeroIfNull(entity.getTailAmount()));
        entity.setTailRatio(zeroIfNull(entity.getTailRatio()));

        Long count = baseMapper.selectCount(Wrappers.<CoContract>lambdaQuery()
            .eq(CoContract::getContractCode, entity.getContractCode())
            .ne(entity.getId() != null, CoContract::getId, entity.getId()));
        if (count != null && count > 0) {
            throw new ServiceException("合同编号已存在，请重新输入");
        }
    }

    /**
     * 校验并批量删除公司合同信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if (isValid) {
            Long paymentCount = coContractPaymentRecordMapper.selectCount(Wrappers.<CoContractPaymentRecord>lambdaQuery()
                .in(CoContractPaymentRecord::getContractId, ids));
            if (paymentCount != null && paymentCount > 0) {
                throw new ServiceException("当前合同已存在收付款记录，无法删除");
            }
        }
        clearContractFiles(ids);
        return baseMapper.deleteByIds(ids) > 0;
    }

    private void enrichContracts(List<CoContractVo> contracts) {
        if (contracts == null || contracts.isEmpty()) {
            return;
        }
        Map<Long, CoRelatedPartyVo> partyMap = loadPartyMap(contracts);
        Map<Long, PjProjectVo> projectMap = loadProjectMap(contracts);
        Map<Long, PaymentSummary> paymentSummaryMap = buildPaymentSummaryMap(
            contracts.stream().map(CoContractVo::getId).collect(Collectors.toSet())
        );

        for (CoContractVo contract : contracts) {
            contract.setOwnerPartyName(resolvePartyName(partyMap, contract.getOwnerPartyId()));
            contract.setPartyBName(resolvePartyName(partyMap, contract.getPartyBId()));
            contract.setQualificationPartyName(resolvePartyName(partyMap, contract.getQualificationPartyId()));

            PjProjectVo project = projectMap.get(contract.getProjectId());
            BigDecimal settlementAmount = project == null ? BigDecimal.ZERO : toBigDecimal(project.getSettlementAmount());
            contract.setProjectName(project == null ? null : project.getProjectName());
            contract.setValidUntil(project == null ? null : project.getExpectedFinishDate());
            contract.setSettlementAmount(settlementAmount);
            contract.setSettlementRatio(calculateRatio(settlementAmount, contract.getContractAmount()));
            contract.setQualityBondAmount(zeroIfNull(contract.getTailAmount()));
            contract.setQualityBondRatio(zeroIfNull(contract.getTailRatio()));

            PaymentSummary paymentSummary = paymentSummaryMap.getOrDefault(contract.getId(), PaymentSummary.empty());
            BigDecimal contractAmount = zeroIfNull(contract.getContractAmount());
            contract.setReceivedAmount(paymentSummary.receivedAmount);
            contract.setPaidAmount(paymentSummary.paidAmount);
            contract.setReceivableAmount(nonNegative(contractAmount.subtract(paymentSummary.receivedAmount)));
            contract.setPayableAmount(nonNegative(contractAmount.subtract(paymentSummary.paidAmount)));
            contract.setReceiptProgress(calculateRatio(paymentSummary.receivedAmount, contractAmount));
            contract.setPaymentProgress(calculateRatio(paymentSummary.paidAmount, contractAmount));
        }
    }

    private Map<Long, CoRelatedPartyVo> loadPartyMap(List<CoContractVo> contracts) {
        Set<Long> ids = contracts.stream()
            .flatMap(contract -> java.util.stream.Stream.of(
                contract.getOwnerPartyId(),
                contract.getPartyBId(),
                contract.getQualificationPartyId()
            ))
            .filter(Objects::nonNull)
            .collect(Collectors.toSet());
        if (ids.isEmpty()) {
            return Collections.emptyMap();
        }
        return coRelatedPartyMapper.selectVoByIds(ids).stream()
            .collect(Collectors.toMap(CoRelatedPartyVo::getId, Function.identity(), (left, right) -> left));
    }

    private Map<Long, PjProjectVo> loadProjectMap(List<CoContractVo> contracts) {
        Set<Long> projectIds = contracts.stream()
            .map(CoContractVo::getProjectId)
            .filter(Objects::nonNull)
            .collect(Collectors.toSet());
        if (projectIds.isEmpty()) {
            return Collections.emptyMap();
        }
        return pjProjectMapper.selectVoByIds(projectIds).stream()
            .collect(Collectors.toMap(PjProjectVo::getId, Function.identity(), (left, right) -> left));
    }

    private Map<Long, PaymentSummary> buildPaymentSummaryMap(Set<Long> contractIds) {
        if (contractIds == null || contractIds.isEmpty()) {
            return Collections.emptyMap();
        }
        List<CoContractPaymentRecord> records = coContractPaymentRecordMapper.selectList(Wrappers.<CoContractPaymentRecord>lambdaQuery()
            .in(CoContractPaymentRecord::getContractId, contractIds));
        return records.stream().collect(Collectors.toMap(
            CoContractPaymentRecord::getContractId,
            PaymentSummary::of,
            PaymentSummary::merge
        ));
    }

    private void applySignDateRangeFilter(LambdaQueryWrapper<CoContract> lqw, Map<String, Object> params) {
        if (params == null || params.isEmpty()) {
            return;
        }
        Date beginSignDate = parseParamDate(params.get("beginSignDate"));
        Date endSignDate = parseParamDate(params.get("endSignDate"));
        if (beginSignDate != null) {
            lqw.ge(CoContract::getSignDate, beginSignDate);
        }
        if (endSignDate != null) {
            lqw.le(CoContract::getSignDate, endSignDate);
        }
    }

    private Date parseParamDate(Object value) {
        if (value instanceof Date date) {
            return date;
        }
        if (value instanceof String str && StringUtils.isNotBlank(str)) {
            try {
                return Timestamp.valueOf(str.replace("T", " "));
            } catch (IllegalArgumentException ignored) {
                return null;
            }
        }
        return null;
    }

    private String resolvePartyName(Map<Long, CoRelatedPartyVo> partyMap, Long partyId) {
        if (partyId == null || partyMap.isEmpty()) {
            return null;
        }
        CoRelatedPartyVo party = partyMap.get(partyId);
        return party == null ? null : party.getCompanyName();
    }

    private BigDecimal zeroIfNull(BigDecimal value) {
        return value == null ? BigDecimal.ZERO : value;
    }

    private BigDecimal toBigDecimal(Number value) {
        if (value == null) {
            return BigDecimal.ZERO;
        }
        if (value instanceof BigDecimal decimal) {
            return decimal;
        }
        return new BigDecimal(String.valueOf(value));
    }

    private BigDecimal calculateRatio(BigDecimal current, BigDecimal total) {
        if (total == null || total.compareTo(BigDecimal.ZERO) <= 0 || current == null) {
            return BigDecimal.ZERO;
        }
        return current.multiply(BigDecimal.valueOf(100)).divide(total, 2, RoundingMode.HALF_UP);
    }

    private BigDecimal nonNegative(BigDecimal value) {
        if (value == null || value.compareTo(BigDecimal.ZERO) < 0) {
            return BigDecimal.ZERO;
        }
        return value;
    }

    private void bindContractFiles(Long contractId, String attachmentOssIds) {
        if (contractId == null) {
            return;
        }
        jdbcTemplate.update(
            "UPDATE sys_file SET business_type = NULL, business_id = NULL, position = NULL WHERE business_type = ? AND business_id = ?",
            CONTRACT_BUSINESS_TYPE, contractId
        );
        for (Long fileId : parseFileIds(attachmentOssIds)) {
            jdbcTemplate.update(
                "UPDATE sys_file SET business_type = ?, business_id = ?, position = ? WHERE id = ?",
                CONTRACT_BUSINESS_TYPE, contractId, CONTRACT_FILE_POSITION, fileId
            );
        }
    }

    private void clearContractFiles(Collection<Long> contractIds) {
        if (contractIds == null || contractIds.isEmpty()) {
            return;
        }
        String placeholders = contractIds.stream().map(id -> "?").collect(Collectors.joining(","));
        List<Object> params = new ArrayList<>();
        params.add(CONTRACT_BUSINESS_TYPE);
        params.addAll(contractIds);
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

    private static final class PaymentSummary {
        private final BigDecimal receivedAmount;
        private final BigDecimal paidAmount;

        private PaymentSummary(BigDecimal receivedAmount, BigDecimal paidAmount) {
            this.receivedAmount = receivedAmount;
            this.paidAmount = paidAmount;
        }

        private static PaymentSummary of(CoContractPaymentRecord record) {
            BigDecimal amount = record.getActualAmount() == null ? BigDecimal.ZERO : record.getActualAmount();
            if (Objects.equals(record.getRecordType(), 1L)) {
                return new PaymentSummary(amount, BigDecimal.ZERO);
            }
            if (Objects.equals(record.getRecordType(), 2L)) {
                return new PaymentSummary(BigDecimal.ZERO, amount);
            }
            return empty();
        }

        private static PaymentSummary merge(PaymentSummary left, PaymentSummary right) {
            return new PaymentSummary(
                left.receivedAmount.add(right.receivedAmount),
                left.paidAmount.add(right.paidAmount)
            );
        }

        private static PaymentSummary empty() {
            return new PaymentSummary(BigDecimal.ZERO, BigDecimal.ZERO);
        }
    }
}
