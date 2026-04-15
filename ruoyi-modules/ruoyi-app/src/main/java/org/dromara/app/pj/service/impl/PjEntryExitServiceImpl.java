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
import org.dromara.app.pj.domain.bo.PjEntryExitBo;
import org.dromara.app.pj.domain.vo.PjEntryExitVo;
import org.dromara.app.pj.domain.PjEntryExit;
import org.dromara.app.pj.mapper.PjEntryExitMapper;
import org.dromara.app.pj.service.IPjEntryExitService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 进出场记录Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class PjEntryExitServiceImpl implements IPjEntryExitService {

    private final PjEntryExitMapper baseMapper;

    /**
     * 查询进出场记录
     *
     * @param id 主键
     * @return 进出场记录
     */
    @Override
    public PjEntryExitVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询进出场记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 进出场记录分页列表
     */
    @Override
    public TableDataInfo<PjEntryExitVo> queryPageList(PjEntryExitBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PjEntryExit> lqw = buildQueryWrapper(bo);
        Page<PjEntryExitVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的进出场记录列表
     *
     * @param bo 查询条件
     * @return 进出场记录列表
     */
    @Override
    public List<PjEntryExitVo> queryList(PjEntryExitBo bo) {
        LambdaQueryWrapper<PjEntryExit> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<PjEntryExit> buildQueryWrapper(PjEntryExitBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PjEntryExit> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(PjEntryExit::getId);
        lqw.eq(bo.getProjectId() != null, PjEntryExit::getProjectId, bo.getProjectId());
        lqw.eq(bo.getRecordDate() != null, PjEntryExit::getRecordDate, bo.getRecordDate());
        lqw.eq(bo.getRecordTypeId() != null, PjEntryExit::getRecordTypeId, bo.getRecordTypeId());
        lqw.eq(bo.getCategoryId() != null, PjEntryExit::getCategoryId, bo.getCategoryId());
        lqw.eq(bo.getQuantity() != null, PjEntryExit::getQuantity, bo.getQuantity());
        lqw.like(StringUtils.isNotBlank(bo.getTargetName()), PjEntryExit::getTargetName, bo.getTargetName());
        lqw.eq(bo.getResponsibleUserId() != null, PjEntryExit::getResponsibleUserId, bo.getResponsibleUserId());
        return lqw;
    }

    /**
     * 新增进出场记录
     *
     * @param bo 进出场记录
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(PjEntryExitBo bo) {
        PjEntryExit add = MapstructUtils.convert(bo, PjEntryExit.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改进出场记录
     *
     * @param bo 进出场记录
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(PjEntryExitBo bo) {
        PjEntryExit update = MapstructUtils.convert(bo, PjEntryExit.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PjEntryExit entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除进出场记录信息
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
