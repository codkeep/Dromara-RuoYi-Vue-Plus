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
import org.dromara.app.pj.domain.bo.PjProjectBo;
import org.dromara.app.pj.domain.vo.PjProjectVo;
import org.dromara.app.pj.domain.PjProject;
import org.dromara.app.pj.mapper.PjProjectMapper;
import org.dromara.app.pj.service.IPjProjectService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 项目信息Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class PjProjectServiceImpl implements IPjProjectService {

    private final PjProjectMapper baseMapper;

    /**
     * 查询项目信息
     *
     * @param id 主键
     * @return 项目信息
     */
    @Override
    public PjProjectVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询项目信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 项目信息分页列表
     */
    @Override
    public TableDataInfo<PjProjectVo> queryPageList(PjProjectBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PjProject> lqw = buildQueryWrapper(bo);
        Page<PjProjectVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的项目信息列表
     *
     * @param bo 查询条件
     * @return 项目信息列表
     */
    @Override
    public List<PjProjectVo> queryList(PjProjectBo bo) {
        LambdaQueryWrapper<PjProject> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<PjProject> buildQueryWrapper(PjProjectBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PjProject> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(PjProject::getId);
        lqw.eq(bo.getYear() != null, PjProject::getYear, bo.getYear());
        lqw.eq(StringUtils.isNotBlank(bo.getProjectCode()), PjProject::getProjectCode, bo.getProjectCode());
        lqw.like(StringUtils.isNotBlank(bo.getProjectName()), PjProject::getProjectName, bo.getProjectName());
        lqw.eq(bo.getTemplateTypeId() != null, PjProject::getTemplateTypeId, bo.getTemplateTypeId());
        lqw.eq(bo.getTemplateId() != null, PjProject::getTemplateId, bo.getTemplateId());
        lqw.eq(StringUtils.isNotBlank(bo.getConstructionUnit()), PjProject::getConstructionUnit, bo.getConstructionUnit());
        lqw.eq(StringUtils.isNotBlank(bo.getContactPerson()), PjProject::getContactPerson, bo.getContactPerson());
        lqw.eq(StringUtils.isNotBlank(bo.getContactPhone()), PjProject::getContactPhone, bo.getContactPhone());
        lqw.eq(StringUtils.isNotBlank(bo.getQualificationUnit()), PjProject::getQualificationUnit, bo.getQualificationUnit());
        lqw.eq(bo.getAcquisitionMethodId() != null, PjProject::getAcquisitionMethodId, bo.getAcquisitionMethodId());
        lqw.eq(bo.getContractAmount() != null, PjProject::getContractAmount, bo.getContractAmount());
        lqw.eq(bo.getSettlementAmount() != null, PjProject::getSettlementAmount, bo.getSettlementAmount());
        lqw.eq(bo.getReceivedAmount() != null, PjProject::getReceivedAmount, bo.getReceivedAmount());
        lqw.eq(bo.getContractSignDate() != null, PjProject::getContractSignDate, bo.getContractSignDate());
        lqw.eq(bo.getDurationDays() != null, PjProject::getDurationDays, bo.getDurationDays());
        lqw.eq(bo.getImplementationStartDate() != null, PjProject::getImplementationStartDate, bo.getImplementationStartDate());
        lqw.eq(bo.getImplementationEndDate() != null, PjProject::getImplementationEndDate, bo.getImplementationEndDate());
        lqw.eq(bo.getExpectedFinishDate() != null, PjProject::getExpectedFinishDate, bo.getExpectedFinishDate());
        lqw.eq(bo.getRemainingDurationDays() != null, PjProject::getRemainingDurationDays, bo.getRemainingDurationDays());
        lqw.eq(bo.getImplementationStageId() != null, PjProject::getImplementationStageId, bo.getImplementationStageId());
        lqw.eq(bo.getProjectProgress() != null, PjProject::getProjectProgress, bo.getProjectProgress());
        lqw.eq(bo.getProjectStatusId() != null, PjProject::getProjectStatusId, bo.getProjectStatusId());
        lqw.eq(bo.getCurrentStageId() != null, PjProject::getCurrentStageId, bo.getCurrentStageId());
        lqw.eq(bo.getProjectDirectorId() != null, PjProject::getProjectDirectorId, bo.getProjectDirectorId());
        lqw.eq(bo.getTechnicalDirectorId() != null, PjProject::getTechnicalDirectorId, bo.getTechnicalDirectorId());
        lqw.eq(bo.getIsArchived() != null, PjProject::getIsArchived, bo.getIsArchived());
        lqw.eq(bo.getArchiveDate() != null, PjProject::getArchiveDate, bo.getArchiveDate());
        lqw.eq(bo.getArchiverId() != null, PjProject::getArchiverId, bo.getArchiverId());
        lqw.eq(StringUtils.isNotBlank(bo.getArchiveNo()), PjProject::getArchiveNo, bo.getArchiveNo());
        lqw.eq(StringUtils.isNotBlank(bo.getProjectAddress()), PjProject::getProjectAddress, bo.getProjectAddress());
        lqw.eq(bo.getProjectScaleId() != null, PjProject::getProjectScaleId, bo.getProjectScaleId());
        lqw.eq(bo.getImportanceLevelId() != null, PjProject::getImportanceLevelId, bo.getImportanceLevelId());
        lqw.eq(bo.getFundSourceId() != null, PjProject::getFundSourceId, bo.getFundSourceId());
        lqw.eq(bo.getIsKeyProject() != null, PjProject::getIsKeyProject, bo.getIsKeyProject());
        if (bo.getRelatedPartyId() != null) {
            Long pid = bo.getRelatedPartyId();
            lqw.apply("EXISTS (SELECT 1 FROM co_contract c WHERE c.del_flag = '0' AND c.project_id = pj_project.id AND (c.owner_party_id = {0} OR c.party_b_id = {0} OR c.qualification_party_id = {0}))", pid);
        }
        return lqw;
    }

    /**
     * 新增项目信息
     *
     * @param bo 项目信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(PjProjectBo bo) {
        PjProject add = MapstructUtils.convert(bo, PjProject.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改项目信息
     *
     * @param bo 项目信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(PjProjectBo bo) {
        PjProject update = MapstructUtils.convert(bo, PjProject.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PjProject entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除项目信息信息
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
