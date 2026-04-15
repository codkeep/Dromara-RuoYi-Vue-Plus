package org.dromara.system.service.impl;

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
import org.dromara.system.domain.bo.SysUserCertificateBo;
import org.dromara.system.domain.vo.SysUserCertificateVo;
import org.dromara.system.domain.SysUserCertificate;
import org.dromara.system.mapper.SysUserCertificateMapper;
import org.dromara.system.service.ISysUserCertificateService;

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
public class SysUserCertificateServiceImpl implements ISysUserCertificateService {

    private final SysUserCertificateMapper baseMapper;

    /**
     * 查询人员证书
     *
     * @param id 主键
     * @return 人员证书
     */
    @Override
    public SysUserCertificateVo queryById(Long id){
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
    public TableDataInfo<SysUserCertificateVo> queryPageList(SysUserCertificateBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<SysUserCertificate> lqw = buildQueryWrapper(bo);
        Page<SysUserCertificateVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的人员证书列表
     *
     * @param bo 查询条件
     * @return 人员证书列表
     */
    @Override
    public List<SysUserCertificateVo> queryList(SysUserCertificateBo bo) {
        LambdaQueryWrapper<SysUserCertificate> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<SysUserCertificate> buildQueryWrapper(SysUserCertificateBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<SysUserCertificate> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(SysUserCertificate::getId);
        lqw.eq(bo.getUserId() != null, SysUserCertificate::getUserId, bo.getUserId());
        lqw.like(StringUtils.isNotBlank(bo.getCertificateName()), SysUserCertificate::getCertificateName, bo.getCertificateName());
        lqw.eq(bo.getCertificateTypeId() != null, SysUserCertificate::getCertificateTypeId, bo.getCertificateTypeId());
        lqw.eq(bo.getCertificateLevelId() != null, SysUserCertificate::getCertificateLevelId, bo.getCertificateLevelId());
        lqw.eq(StringUtils.isNotBlank(bo.getCertificateNo()), SysUserCertificate::getCertificateNo, bo.getCertificateNo());
        lqw.eq(StringUtils.isNotBlank(bo.getIssuingAuthority()), SysUserCertificate::getIssuingAuthority, bo.getIssuingAuthority());
        lqw.eq(bo.getValidityType() != null, SysUserCertificate::getValidityType, bo.getValidityType());
        lqw.eq(bo.getValidStartDate() != null, SysUserCertificate::getValidStartDate, bo.getValidStartDate());
        lqw.eq(bo.getValidEndDate() != null, SysUserCertificate::getValidEndDate, bo.getValidEndDate());
        lqw.eq(bo.getProjectUsageLimit() != null, SysUserCertificate::getProjectUsageLimit, bo.getProjectUsageLimit());
        return lqw;
    }

    /**
     * 新增人员证书
     *
     * @param bo 人员证书
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(SysUserCertificateBo bo) {
        SysUserCertificate add = MapstructUtils.convert(bo, SysUserCertificate.class);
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
    public Boolean updateByBo(SysUserCertificateBo bo) {
        SysUserCertificate update = MapstructUtils.convert(bo, SysUserCertificate.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(SysUserCertificate entity){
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
