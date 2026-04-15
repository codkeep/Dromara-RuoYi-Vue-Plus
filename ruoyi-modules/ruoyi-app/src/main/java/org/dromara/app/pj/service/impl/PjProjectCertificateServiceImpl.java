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
import org.dromara.app.pj.domain.bo.PjProjectCertificateBo;
import org.dromara.app.pj.domain.vo.PjProjectCertificateVo;
import org.dromara.app.pj.domain.PjProjectCertificate;
import org.dromara.app.pj.mapper.PjProjectCertificateMapper;
import org.dromara.app.pj.service.IPjProjectCertificateService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 用户角色定义Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class PjProjectCertificateServiceImpl implements IPjProjectCertificateService {

    private final PjProjectCertificateMapper baseMapper;

    /**
     * 查询用户角色定义
     *
     * @param id 主键
     * @return 用户角色定义
     */
    @Override
    public PjProjectCertificateVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询用户角色定义列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 用户角色定义分页列表
     */
    @Override
    public TableDataInfo<PjProjectCertificateVo> queryPageList(PjProjectCertificateBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PjProjectCertificate> lqw = buildQueryWrapper(bo);
        Page<PjProjectCertificateVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的用户角色定义列表
     *
     * @param bo 查询条件
     * @return 用户角色定义列表
     */
    @Override
    public List<PjProjectCertificateVo> queryList(PjProjectCertificateBo bo) {
        LambdaQueryWrapper<PjProjectCertificate> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<PjProjectCertificate> buildQueryWrapper(PjProjectCertificateBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PjProjectCertificate> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(PjProjectCertificate::getId);
        lqw.eq(bo.getProjectId() != null, PjProjectCertificate::getProjectId, bo.getProjectId());
        lqw.eq(bo.getCertificateId() != null, PjProjectCertificate::getCertificateId, bo.getCertificateId());
        return lqw;
    }

    /**
     * 新增用户角色定义
     *
     * @param bo 用户角色定义
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(PjProjectCertificateBo bo) {
        PjProjectCertificate add = MapstructUtils.convert(bo, PjProjectCertificate.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改用户角色定义
     *
     * @param bo 用户角色定义
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(PjProjectCertificateBo bo) {
        PjProjectCertificate update = MapstructUtils.convert(bo, PjProjectCertificate.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PjProjectCertificate entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除用户角色定义信息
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
