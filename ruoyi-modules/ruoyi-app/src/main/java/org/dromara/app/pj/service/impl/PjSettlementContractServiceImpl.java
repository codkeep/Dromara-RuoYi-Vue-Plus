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
import org.dromara.app.pj.domain.bo.PjSettlementContractBo;
import org.dromara.app.pj.domain.vo.PjSettlementContractVo;
import org.dromara.app.pj.domain.PjSettlementContract;
import org.dromara.app.pj.mapper.PjSettlementContractMapper;
import org.dromara.app.pj.service.IPjSettlementContractService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 结算关联合同Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class PjSettlementContractServiceImpl implements IPjSettlementContractService {

    private final PjSettlementContractMapper baseMapper;

    /**
     * 查询结算关联合同
     *
     * @param id 主键
     * @return 结算关联合同
     */
    @Override
    public PjSettlementContractVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询结算关联合同列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 结算关联合同分页列表
     */
    @Override
    public TableDataInfo<PjSettlementContractVo> queryPageList(PjSettlementContractBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PjSettlementContract> lqw = buildQueryWrapper(bo);
        Page<PjSettlementContractVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的结算关联合同列表
     *
     * @param bo 查询条件
     * @return 结算关联合同列表
     */
    @Override
    public List<PjSettlementContractVo> queryList(PjSettlementContractBo bo) {
        LambdaQueryWrapper<PjSettlementContract> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<PjSettlementContract> buildQueryWrapper(PjSettlementContractBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PjSettlementContract> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(PjSettlementContract::getId);
        lqw.eq(bo.getSettlementRecordId() != null, PjSettlementContract::getSettlementRecordId, bo.getSettlementRecordId());
        lqw.eq(bo.getContractId() != null, PjSettlementContract::getContractId, bo.getContractId());
        return lqw;
    }

    /**
     * 新增结算关联合同
     *
     * @param bo 结算关联合同
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(PjSettlementContractBo bo) {
        PjSettlementContract add = MapstructUtils.convert(bo, PjSettlementContract.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改结算关联合同
     *
     * @param bo 结算关联合同
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(PjSettlementContractBo bo) {
        PjSettlementContract update = MapstructUtils.convert(bo, PjSettlementContract.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PjSettlementContract entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除结算关联合同信息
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
