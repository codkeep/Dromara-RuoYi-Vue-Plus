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
import org.dromara.app.co.domain.bo.CoTenderBo;
import org.dromara.app.co.domain.vo.CoTenderVo;
import org.dromara.app.co.domain.CoTender;
import org.dromara.app.co.mapper.CoTenderMapper;
import org.dromara.app.co.service.ICoTenderService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 招标主Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class CoTenderServiceImpl implements ICoTenderService {

    private final CoTenderMapper baseMapper;

    /**
     * 查询招标主
     *
     * @param id 主键
     * @return 招标主
     */
    @Override
    public CoTenderVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询招标主列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 招标主分页列表
     */
    @Override
    public TableDataInfo<CoTenderVo> queryPageList(CoTenderBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<CoTender> lqw = buildQueryWrapper(bo);
        Page<CoTenderVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的招标主列表
     *
     * @param bo 查询条件
     * @return 招标主列表
     */
    @Override
    public List<CoTenderVo> queryList(CoTenderBo bo) {
        LambdaQueryWrapper<CoTender> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<CoTender> buildQueryWrapper(CoTenderBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<CoTender> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(CoTender::getId);
        lqw.like(StringUtils.isNotBlank(bo.getProjectName()), CoTender::getProjectName, bo.getProjectName());
        lqw.eq(bo.getTenderMethodId() != null, CoTender::getTenderMethodId, bo.getTenderMethodId());
        lqw.eq(bo.getAttachmentCount() != null, CoTender::getAttachmentCount, bo.getAttachmentCount());
        lqw.eq(bo.getBidOpenTime() != null, CoTender::getBidOpenTime, bo.getBidOpenTime());
        lqw.eq(bo.getBidStartTime() != null, CoTender::getBidStartTime, bo.getBidStartTime());
        lqw.eq(bo.getBidEndTime() != null, CoTender::getBidEndTime, bo.getBidEndTime());
        lqw.eq(StringUtils.isNotBlank(bo.getTenderRequirement()), CoTender::getTenderRequirement, bo.getTenderRequirement());
        lqw.eq(bo.getWinningSupplierId() != null, CoTender::getWinningSupplierId, bo.getWinningSupplierId());
        lqw.eq(bo.getWinningPrice() != null, CoTender::getWinningPrice, bo.getWinningPrice());
        return lqw;
    }

    /**
     * 新增招标主
     *
     * @param bo 招标主
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(CoTenderBo bo) {
        CoTender add = MapstructUtils.convert(bo, CoTender.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改招标主
     *
     * @param bo 招标主
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(CoTenderBo bo) {
        CoTender update = MapstructUtils.convert(bo, CoTender.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(CoTender entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除招标主信息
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
