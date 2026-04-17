package org.dromara.app.co.service.impl;

import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.app.co.domain.CoContract;
import org.springframework.stereotype.Service;
import org.dromara.app.co.domain.bo.CoContractPaymentRecordBo;
import org.dromara.app.co.domain.vo.CoContractPaymentRecordVo;
import org.dromara.app.co.domain.CoContractPaymentRecord;
import org.dromara.app.co.mapper.CoContractMapper;
import org.dromara.app.co.mapper.CoContractPaymentRecordMapper;
import org.dromara.app.co.service.ICoContractPaymentRecordService;
import org.dromara.common.core.exception.ServiceException;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 合同收付款记录Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class CoContractPaymentRecordServiceImpl implements ICoContractPaymentRecordService {

    private final CoContractPaymentRecordMapper baseMapper;
    private final CoContractMapper coContractMapper;

    /**
     * 查询合同收付款记录
     *
     * @param id 主键
     * @return 合同收付款记录
     */
    @Override
    public CoContractPaymentRecordVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询合同收付款记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 合同收付款记录分页列表
     */
    @Override
    public TableDataInfo<CoContractPaymentRecordVo> queryPageList(CoContractPaymentRecordBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<CoContractPaymentRecord> lqw = buildQueryWrapper(bo);
        Page<CoContractPaymentRecordVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的合同收付款记录列表
     *
     * @param bo 查询条件
     * @return 合同收付款记录列表
     */
    @Override
    public List<CoContractPaymentRecordVo> queryList(CoContractPaymentRecordBo bo) {
        LambdaQueryWrapper<CoContractPaymentRecord> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<CoContractPaymentRecord> buildQueryWrapper(CoContractPaymentRecordBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<CoContractPaymentRecord> lqw = Wrappers.lambdaQuery();
        lqw.orderByDesc(CoContractPaymentRecord::getActualDate).orderByDesc(CoContractPaymentRecord::getId);
        lqw.eq(bo.getContractId() != null, CoContractPaymentRecord::getContractId, bo.getContractId());
        lqw.eq(bo.getRecordType() != null, CoContractPaymentRecord::getRecordType, bo.getRecordType());
        lqw.eq(bo.getActualDate() != null, CoContractPaymentRecord::getActualDate, bo.getActualDate());
        lqw.eq(bo.getActualAmount() != null, CoContractPaymentRecord::getActualAmount, bo.getActualAmount());
        lqw.eq(bo.getPaymentMethodId() != null, CoContractPaymentRecord::getPaymentMethodId, bo.getPaymentMethodId());
        lqw.eq(StringUtils.isNotBlank(bo.getVoucherNo()), CoContractPaymentRecord::getVoucherNo, bo.getVoucherNo());
        lqw.like(StringUtils.isNotBlank(bo.getRecordDesc()), CoContractPaymentRecord::getRecordDesc, bo.getRecordDesc());
        return lqw;
    }

    /**
     * 新增合同收付款记录
     *
     * @param bo 合同收付款记录
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(CoContractPaymentRecordBo bo) {
        CoContractPaymentRecord add = MapstructUtils.convert(bo, CoContractPaymentRecord.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改合同收付款记录
     *
     * @param bo 合同收付款记录
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(CoContractPaymentRecordBo bo) {
        CoContractPaymentRecord update = MapstructUtils.convert(bo, CoContractPaymentRecord.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(CoContractPaymentRecord entity){
        CoContract contract = coContractMapper.selectById(entity.getContractId());
        if (contract == null) {
            throw new ServiceException("关联合同不存在，请刷新后重试");
        }
        if (entity.getActualAmount() != null && entity.getActualAmount().compareTo(BigDecimal.ZERO) < 0) {
            throw new ServiceException("实际金额不能小于0");
        }
        entity.setActualAmount(entity.getActualAmount() == null ? BigDecimal.ZERO : entity.getActualAmount());
        entity.setVoucherNo(StringUtils.trim(entity.getVoucherNo()));
        entity.setRecordDesc(StringUtils.trim(entity.getRecordDesc()));
        entity.setRemark(StringUtils.trim(entity.getRemark()));
    }

    /**
     * 校验并批量删除合同收付款记录信息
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
