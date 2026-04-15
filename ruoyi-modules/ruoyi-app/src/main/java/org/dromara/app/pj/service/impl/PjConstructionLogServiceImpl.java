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
import org.dromara.app.pj.domain.bo.PjConstructionLogBo;
import org.dromara.app.pj.domain.vo.PjConstructionLogVo;
import org.dromara.app.pj.domain.PjConstructionLog;
import org.dromara.app.pj.mapper.PjConstructionLogMapper;
import org.dromara.app.pj.service.IPjConstructionLogService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 施工日志Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class PjConstructionLogServiceImpl implements IPjConstructionLogService {

    private final PjConstructionLogMapper baseMapper;

    /**
     * 查询施工日志
     *
     * @param id 主键
     * @return 施工日志
     */
    @Override
    public PjConstructionLogVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询施工日志列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 施工日志分页列表
     */
    @Override
    public TableDataInfo<PjConstructionLogVo> queryPageList(PjConstructionLogBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PjConstructionLog> lqw = buildQueryWrapper(bo);
        Page<PjConstructionLogVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的施工日志列表
     *
     * @param bo 查询条件
     * @return 施工日志列表
     */
    @Override
    public List<PjConstructionLogVo> queryList(PjConstructionLogBo bo) {
        LambdaQueryWrapper<PjConstructionLog> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<PjConstructionLog> buildQueryWrapper(PjConstructionLogBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PjConstructionLog> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(PjConstructionLog::getId);
        lqw.eq(bo.getProjectId() != null, PjConstructionLog::getProjectId, bo.getProjectId());
        lqw.eq(bo.getLogDate() != null, PjConstructionLog::getLogDate, bo.getLogDate());
        lqw.eq(bo.getWeatherId() != null, PjConstructionLog::getWeatherId, bo.getWeatherId());
        lqw.eq(StringUtils.isNotBlank(bo.getWorkContent()), PjConstructionLog::getWorkContent, bo.getWorkContent());
        lqw.eq(bo.getLaborInputCount() != null, PjConstructionLog::getLaborInputCount, bo.getLaborInputCount());
        lqw.eq(StringUtils.isNotBlank(bo.getEquipmentUsage()), PjConstructionLog::getEquipmentUsage, bo.getEquipmentUsage());
        lqw.eq(StringUtils.isNotBlank(bo.getProgressStatus()), PjConstructionLog::getProgressStatus, bo.getProgressStatus());
        lqw.eq(bo.getReportUserId() != null, PjConstructionLog::getReportUserId, bo.getReportUserId());
        lqw.eq(StringUtils.isNotBlank(bo.getQualityStatus()), PjConstructionLog::getQualityStatus, bo.getQualityStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getSafetyStatus()), PjConstructionLog::getSafetyStatus, bo.getSafetyStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getIssueRecord()), PjConstructionLog::getIssueRecord, bo.getIssueRecord());
        return lqw;
    }

    /**
     * 新增施工日志
     *
     * @param bo 施工日志
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(PjConstructionLogBo bo) {
        PjConstructionLog add = MapstructUtils.convert(bo, PjConstructionLog.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改施工日志
     *
     * @param bo 施工日志
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(PjConstructionLogBo bo) {
        PjConstructionLog update = MapstructUtils.convert(bo, PjConstructionLog.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PjConstructionLog entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除施工日志信息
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
