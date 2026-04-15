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
import org.dromara.app.pj.domain.bo.PjProjectUserCertificateBo;
import org.dromara.app.pj.domain.vo.PjProjectUserCertificateVo;
import org.dromara.app.pj.domain.PjProjectUserCertificate;
import org.dromara.app.pj.mapper.PjProjectUserCertificateMapper;
import org.dromara.app.pj.service.IPjProjectUserCertificateService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 人员证书Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class PjProjectUserCertificateServiceImpl implements IPjProjectUserCertificateService {

    private final PjProjectUserCertificateMapper baseMapper;

    /**
     * 查询人员证书
     *
     * @param id 主键
     * @return 人员证书
     */
    @Override
    public PjProjectUserCertificateVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询人员证书列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 人员证书分页列表
     */
    @Override
    public TableDataInfo<PjProjectUserCertificateVo> queryPageList(PjProjectUserCertificateBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PjProjectUserCertificate> lqw = buildQueryWrapper(bo);
        Page<PjProjectUserCertificateVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的人员证书列表
     *
     * @param bo 查询条件
     * @return 人员证书列表
     */
    @Override
    public List<PjProjectUserCertificateVo> queryList(PjProjectUserCertificateBo bo) {
        LambdaQueryWrapper<PjProjectUserCertificate> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<PjProjectUserCertificate> buildQueryWrapper(PjProjectUserCertificateBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PjProjectUserCertificate> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(PjProjectUserCertificate::getId);
        lqw.eq(bo.getProjectUserId() != null, PjProjectUserCertificate::getProjectUserId, bo.getProjectUserId());
        lqw.like(StringUtils.isNotBlank(bo.getCertificateName()), PjProjectUserCertificate::getCertificateName, bo.getCertificateName());
        lqw.eq(bo.getCertificateTypeId() != null, PjProjectUserCertificate::getCertificateTypeId, bo.getCertificateTypeId());
        lqw.eq(bo.getCertificateLevelId() != null, PjProjectUserCertificate::getCertificateLevelId, bo.getCertificateLevelId());
        lqw.eq(StringUtils.isNotBlank(bo.getCertificateNo()), PjProjectUserCertificate::getCertificateNo, bo.getCertificateNo());
        lqw.eq(StringUtils.isNotBlank(bo.getIssuingAuthority()), PjProjectUserCertificate::getIssuingAuthority, bo.getIssuingAuthority());
        lqw.eq(bo.getValidityType() != null, PjProjectUserCertificate::getValidityType, bo.getValidityType());
        lqw.eq(bo.getValidStartDate() != null, PjProjectUserCertificate::getValidStartDate, bo.getValidStartDate());
        lqw.eq(bo.getValidEndDate() != null, PjProjectUserCertificate::getValidEndDate, bo.getValidEndDate());
        lqw.eq(bo.getProjectUsageLimit() != null, PjProjectUserCertificate::getProjectUsageLimit, bo.getProjectUsageLimit());
        return lqw;
    }

    /**
     * 新增人员证书
     *
     * @param bo 人员证书
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(PjProjectUserCertificateBo bo) {
        PjProjectUserCertificate add = MapstructUtils.convert(bo, PjProjectUserCertificate.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改人员证书
     *
     * @param bo 人员证书
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(PjProjectUserCertificateBo bo) {
        PjProjectUserCertificate update = MapstructUtils.convert(bo, PjProjectUserCertificate.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PjProjectUserCertificate entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除人员证书信息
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
