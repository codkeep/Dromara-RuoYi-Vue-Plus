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
import org.dromara.app.co.domain.bo.CoBidBo;
import org.dromara.app.co.domain.vo.CoBidVo;
import org.dromara.app.co.domain.CoBid;
import org.dromara.app.co.mapper.CoBidMapper;
import org.dromara.app.co.service.ICoBidService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 投标主Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class CoBidServiceImpl implements ICoBidService {

    private final CoBidMapper baseMapper;

    /**
     * 查询投标主
     *
     * @param id 主键
     * @return 投标主
     */
    @Override
    public CoBidVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询投标主列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 投标主分页列表
     */
    @Override
    public TableDataInfo<CoBidVo> queryPageList(CoBidBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<CoBid> lqw = buildQueryWrapper(bo);
        Page<CoBidVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的投标主列表
     *
     * @param bo 查询条件
     * @return 投标主列表
     */
    @Override
    public List<CoBidVo> queryList(CoBidBo bo) {
        LambdaQueryWrapper<CoBid> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<CoBid> buildQueryWrapper(CoBidBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<CoBid> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(CoBid::getId);
        lqw.like(StringUtils.isNotBlank(bo.getProjectName()), CoBid::getProjectName, bo.getProjectName());
        lqw.eq(StringUtils.isNotBlank(bo.getProjectCode()), CoBid::getProjectCode, bo.getProjectCode());
        lqw.eq(StringUtils.isNotBlank(bo.getTenderUnit()), CoBid::getTenderUnit, bo.getTenderUnit());
        lqw.eq(StringUtils.isNotBlank(bo.getTenderUnitContactPerson()), CoBid::getTenderUnitContactPerson, bo.getTenderUnitContactPerson());
        lqw.eq(StringUtils.isNotBlank(bo.getTenderUnitContactPhone()), CoBid::getTenderUnitContactPhone, bo.getTenderUnitContactPhone());
        lqw.eq(StringUtils.isNotBlank(bo.getTenderAgency()), CoBid::getTenderAgency, bo.getTenderAgency());
        lqw.eq(StringUtils.isNotBlank(bo.getTenderAgencyContactPerson()), CoBid::getTenderAgencyContactPerson, bo.getTenderAgencyContactPerson());
        lqw.eq(StringUtils.isNotBlank(bo.getTenderAgencyPhone()), CoBid::getTenderAgencyPhone, bo.getTenderAgencyPhone());
        lqw.eq(bo.getProjectManagerId() != null, CoBid::getProjectManagerId, bo.getProjectManagerId());
        lqw.eq(StringUtils.isNotBlank(bo.getProjectDesc()), CoBid::getProjectDesc, bo.getProjectDesc());
        lqw.eq(bo.getRegistrationDeadline() != null, CoBid::getRegistrationDeadline, bo.getRegistrationDeadline());
        lqw.eq(bo.getBidOpenTime() != null, CoBid::getBidOpenTime, bo.getBidOpenTime());
        lqw.eq(StringUtils.isNotBlank(bo.getQuoteInfo()), CoBid::getQuoteInfo, bo.getQuoteInfo());
        lqw.eq(bo.getBidStatusId() != null, CoBid::getBidStatusId, bo.getBidStatusId());
        lqw.eq(bo.getBidBondAmount() != null, CoBid::getBidBondAmount, bo.getBidBondAmount());
        lqw.eq(bo.getBidBondFormId() != null, CoBid::getBidBondFormId, bo.getBidBondFormId());
        lqw.eq(bo.getBidBondStatusId() != null, CoBid::getBidBondStatusId, bo.getBidBondStatusId());
        return lqw;
    }

    /**
     * 新增投标主
     *
     * @param bo 投标主
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(CoBidBo bo) {
        CoBid add = MapstructUtils.convert(bo, CoBid.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改投标主
     *
     * @param bo 投标主
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(CoBidBo bo) {
        CoBid update = MapstructUtils.convert(bo, CoBid.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(CoBid entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除投标主信息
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
