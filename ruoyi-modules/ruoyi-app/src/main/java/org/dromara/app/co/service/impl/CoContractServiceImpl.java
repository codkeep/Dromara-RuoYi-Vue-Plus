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
import org.springframework.stereotype.Service;
import org.dromara.app.co.domain.bo.CoContractBo;
import org.dromara.app.co.domain.vo.CoContractVo;
import org.dromara.app.co.domain.CoContract;
import org.dromara.app.co.mapper.CoContractMapper;
import org.dromara.app.co.service.ICoContractService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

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

    private final CoContractMapper baseMapper;

    /**
     * 查询公司合同
     *
     * @param id 主键
     * @return 公司合同
     */
    @Override
    public CoContractVo queryById(Long id){
        return baseMapper.selectVoById(id);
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
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<CoContract> buildQueryWrapper(CoContractBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<CoContract> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(CoContract::getId);
        lqw.eq(bo.getContractCategory() != null, CoContract::getContractCategory, bo.getContractCategory());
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
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(CoContract entity){
        //TODO 做一些数据校验,如唯一约束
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
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteByIds(ids) > 0;
    }
}
