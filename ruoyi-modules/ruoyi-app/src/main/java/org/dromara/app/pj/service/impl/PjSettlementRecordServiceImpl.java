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
import org.dromara.app.pj.domain.bo.PjSettlementRecordBo;
import org.dromara.app.pj.domain.vo.PjSettlementRecordVo;
import org.dromara.app.pj.domain.PjSettlementRecord;
import org.dromara.app.pj.mapper.PjSettlementRecordMapper;
import org.dromara.app.pj.service.IPjSettlementRecordService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 项目结算记录Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class PjSettlementRecordServiceImpl implements IPjSettlementRecordService {

    private final PjSettlementRecordMapper baseMapper;

    /**
     * 查询项目结算记录
     *
     * @param id 主键
     * @return 项目结算记录
     */
    @Override
    public PjSettlementRecordVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询项目结算记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 项目结算记录分页列表
     */
    @Override
    public TableDataInfo<PjSettlementRecordVo> queryPageList(PjSettlementRecordBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PjSettlementRecord> lqw = buildQueryWrapper(bo);
        Page<PjSettlementRecordVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的项目结算记录列表
     *
     * @param bo 查询条件
     * @return 项目结算记录列表
     */
    @Override
    public List<PjSettlementRecordVo> queryList(PjSettlementRecordBo bo) {
        LambdaQueryWrapper<PjSettlementRecord> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<PjSettlementRecord> buildQueryWrapper(PjSettlementRecordBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PjSettlementRecord> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(PjSettlementRecord::getId);
        lqw.eq(bo.getProjectId() != null, PjSettlementRecord::getProjectId, bo.getProjectId());
        lqw.eq(bo.getSettlementType() != null, PjSettlementRecord::getSettlementType, bo.getSettlementType());
        lqw.eq(bo.getContractTypeId() != null, PjSettlementRecord::getContractTypeId, bo.getContractTypeId());
        lqw.eq(StringUtils.isNotBlank(bo.getSettlementCompany()), PjSettlementRecord::getSettlementCompany, bo.getSettlementCompany());
        lqw.eq(bo.getSettlementDate() != null, PjSettlementRecord::getSettlementDate, bo.getSettlementDate());
        lqw.eq(bo.getSettlementAmount() != null, PjSettlementRecord::getSettlementAmount, bo.getSettlementAmount());
        lqw.eq(StringUtils.isNotBlank(bo.getSettlementAmountUnit()), PjSettlementRecord::getSettlementAmountUnit, bo.getSettlementAmountUnit());
        lqw.eq(bo.getContractRatio() != null, PjSettlementRecord::getContractRatio, bo.getContractRatio());
        lqw.eq(bo.getRetentionRatio() != null, PjSettlementRecord::getRetentionRatio, bo.getRetentionRatio());
        lqw.eq(bo.getRetentionAmount() != null, PjSettlementRecord::getRetentionAmount, bo.getRetentionAmount());
        lqw.eq(StringUtils.isNotBlank(bo.getRetentionAmountUnit()), PjSettlementRecord::getRetentionAmountUnit, bo.getRetentionAmountUnit());
        return lqw;
    }

    /**
     * 新增项目结算记录
     *
     * @param bo 项目结算记录
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(PjSettlementRecordBo bo) {
        PjSettlementRecord add = MapstructUtils.convert(bo, PjSettlementRecord.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改项目结算记录
     *
     * @param bo 项目结算记录
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(PjSettlementRecordBo bo) {
        PjSettlementRecord update = MapstructUtils.convert(bo, PjSettlementRecord.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PjSettlementRecord entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除项目结算记录信息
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
