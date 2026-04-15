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
import org.dromara.app.pj.domain.bo.PjChangeRecordBo;
import org.dromara.app.pj.domain.vo.PjChangeRecordVo;
import org.dromara.app.pj.domain.PjChangeRecord;
import org.dromara.app.pj.mapper.PjChangeRecordMapper;
import org.dromara.app.pj.service.IPjChangeRecordService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 项目变更记录Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class PjChangeRecordServiceImpl implements IPjChangeRecordService {

    private final PjChangeRecordMapper baseMapper;

    /**
     * 查询项目变更记录
     *
     * @param id 主键
     * @return 项目变更记录
     */
    @Override
    public PjChangeRecordVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询项目变更记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 项目变更记录分页列表
     */
    @Override
    public TableDataInfo<PjChangeRecordVo> queryPageList(PjChangeRecordBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PjChangeRecord> lqw = buildQueryWrapper(bo);
        Page<PjChangeRecordVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的项目变更记录列表
     *
     * @param bo 查询条件
     * @return 项目变更记录列表
     */
    @Override
    public List<PjChangeRecordVo> queryList(PjChangeRecordBo bo) {
        LambdaQueryWrapper<PjChangeRecord> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<PjChangeRecord> buildQueryWrapper(PjChangeRecordBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PjChangeRecord> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(PjChangeRecord::getId);
        lqw.eq(bo.getProjectId() != null, PjChangeRecord::getProjectId, bo.getProjectId());
        lqw.eq(StringUtils.isNotBlank(bo.getChangeTitle()), PjChangeRecord::getChangeTitle, bo.getChangeTitle());
        lqw.eq(bo.getChangeTypeId() != null, PjChangeRecord::getChangeTypeId, bo.getChangeTypeId());
        lqw.eq(bo.getChangeAmount() != null, PjChangeRecord::getChangeAmount, bo.getChangeAmount());
        lqw.eq(StringUtils.isNotBlank(bo.getChangeReason()), PjChangeRecord::getChangeReason, bo.getChangeReason());
        lqw.eq(StringUtils.isNotBlank(bo.getChangeDesc()), PjChangeRecord::getChangeDesc, bo.getChangeDesc());
        return lqw;
    }

    /**
     * 新增项目变更记录
     *
     * @param bo 项目变更记录
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(PjChangeRecordBo bo) {
        PjChangeRecord add = MapstructUtils.convert(bo, PjChangeRecord.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改项目变更记录
     *
     * @param bo 项目变更记录
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(PjChangeRecordBo bo) {
        PjChangeRecord update = MapstructUtils.convert(bo, PjChangeRecord.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PjChangeRecord entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除项目变更记录信息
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
