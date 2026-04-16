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
import org.dromara.app.co.domain.bo.CoRelatedPartyBo;
import org.dromara.app.co.domain.vo.CoRelatedPartyVo;
import org.dromara.app.co.domain.CoRelatedParty;
import org.dromara.app.co.mapper.CoRelatedPartyMapper;
import org.dromara.app.co.service.ICoRelatedPartyService;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 相关方信息Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class CoRelatedPartyServiceImpl implements ICoRelatedPartyService {

    private final CoRelatedPartyMapper baseMapper;

    /**
     * 查询相关方信息
     *
     * @param id 主键
     * @return 相关方信息
     */
    @Override
    public CoRelatedPartyVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询相关方信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 相关方信息分页列表
     */
    @Override
    public TableDataInfo<CoRelatedPartyVo> queryPageList(CoRelatedPartyBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<CoRelatedParty> lqw = buildQueryWrapper(bo);
        Page<CoRelatedPartyVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的相关方信息列表
     *
     * @param bo 查询条件
     * @return 相关方信息列表
     */
    @Override
    public List<CoRelatedPartyVo> queryList(CoRelatedPartyBo bo) {
        LambdaQueryWrapper<CoRelatedParty> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<CoRelatedParty> buildQueryWrapper(CoRelatedPartyBo bo) {
        LambdaQueryWrapper<CoRelatedParty> lqw = Wrappers.lambdaQuery();
        lqw.orderByDesc(CoRelatedParty::getUpdateTime).orderByDesc(CoRelatedParty::getId);
        if (StringUtils.isNotBlank(bo.getKeyword())) {
            String kw = bo.getKeyword().trim();
            lqw.and(w -> w.like(CoRelatedParty::getCompanyName, kw).or().like(CoRelatedParty::getContactPerson, kw));
        }
        lqw.like(StringUtils.isNotBlank(bo.getCompanyName()), CoRelatedParty::getCompanyName, bo.getCompanyName());
        lqw.eq(StringUtils.isNotBlank(bo.getCompanyCode()), CoRelatedParty::getCompanyCode, bo.getCompanyCode());
        lqw.eq(bo.getCompanyTypeId() != null, CoRelatedParty::getCompanyTypeId, bo.getCompanyTypeId());
        lqw.eq(bo.getCompanyStatus() != null, CoRelatedParty::getCompanyStatus, bo.getCompanyStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getContactPerson()), CoRelatedParty::getContactPerson, bo.getContactPerson());
        lqw.eq(StringUtils.isNotBlank(bo.getContactPhone()), CoRelatedParty::getContactPhone, bo.getContactPhone());
        lqw.eq(StringUtils.isNotBlank(bo.getEmail()), CoRelatedParty::getEmail, bo.getEmail());
        lqw.eq(StringUtils.isNotBlank(bo.getRegisterAddress()), CoRelatedParty::getRegisterAddress, bo.getRegisterAddress());
        lqw.eq(StringUtils.isNotBlank(bo.getBusinessScope()), CoRelatedParty::getBusinessScope, bo.getBusinessScope());
        return lqw;
    }

    @Override
    public Map<String, Long> queryTypeStats() {
        Map<String, Long> ret = new LinkedHashMap<>();
        ret.put("partnerCount", baseMapper.selectCount(Wrappers.<CoRelatedParty>lambdaQuery().eq(CoRelatedParty::getCompanyTypeId, 1L)));
        ret.put("serviceCount", baseMapper.selectCount(Wrappers.<CoRelatedParty>lambdaQuery().eq(CoRelatedParty::getCompanyTypeId, 2L)));
        ret.put("supplierCount", baseMapper.selectCount(Wrappers.<CoRelatedParty>lambdaQuery().eq(CoRelatedParty::getCompanyTypeId, 3L)));
        ret.put("totalCount", baseMapper.selectCount(Wrappers.<CoRelatedParty>lambdaQuery()));
        return ret;
    }

    /**
     * 新增相关方信息
     *
     * @param bo 相关方信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(CoRelatedPartyBo bo) {
        CoRelatedParty add = MapstructUtils.convert(bo, CoRelatedParty.class);
        if (add.getCompanyStatus() == null) {
            add.setCompanyStatus(1L);
        }
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改相关方信息
     *
     * @param bo 相关方信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(CoRelatedPartyBo bo) {
        CoRelatedParty update = MapstructUtils.convert(bo, CoRelatedParty.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(CoRelatedParty entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除相关方信息信息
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
