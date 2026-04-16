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
import org.dromara.app.co.domain.bo.CoTenderSupplierBo;
import org.dromara.app.co.domain.vo.CoTenderSupplierVo;
import org.dromara.app.co.domain.CoTenderSupplier;
import org.dromara.app.co.mapper.CoTenderSupplierMapper;
import org.dromara.app.co.service.ICoTenderSupplierService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 招标供应商Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class CoTenderSupplierServiceImpl implements ICoTenderSupplierService {

    private final CoTenderSupplierMapper baseMapper;

    /**
     * 查询招标供应商
     *
     * @param id 主键
     * @return 招标供应商
     */
    @Override
    public CoTenderSupplierVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询招标供应商列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 招标供应商分页列表
     */
    @Override
    public TableDataInfo<CoTenderSupplierVo> queryPageList(CoTenderSupplierBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<CoTenderSupplier> lqw = buildQueryWrapper(bo);
        Page<CoTenderSupplierVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的招标供应商列表
     *
     * @param bo 查询条件
     * @return 招标供应商列表
     */
    @Override
    public List<CoTenderSupplierVo> queryList(CoTenderSupplierBo bo) {
        LambdaQueryWrapper<CoTenderSupplier> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<CoTenderSupplier> buildQueryWrapper(CoTenderSupplierBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<CoTenderSupplier> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(CoTenderSupplier::getId);
        lqw.eq(bo.getTenderId() != null, CoTenderSupplier::getTenderId, bo.getTenderId());
        lqw.like(StringUtils.isNotBlank(bo.getSupplierName()), CoTenderSupplier::getSupplierName, bo.getSupplierName());
        lqw.eq(StringUtils.isNotBlank(bo.getContactPerson()), CoTenderSupplier::getContactPerson, bo.getContactPerson());
        lqw.eq(StringUtils.isNotBlank(bo.getContactPhone()), CoTenderSupplier::getContactPhone, bo.getContactPhone());
        lqw.eq(StringUtils.isNotBlank(bo.getCompanyAddress()), CoTenderSupplier::getCompanyAddress, bo.getCompanyAddress());
        lqw.eq(StringUtils.isNotBlank(bo.getQuoteInfo()), CoTenderSupplier::getQuoteInfo, bo.getQuoteInfo());
        return lqw;
    }

    /**
     * 新增招标供应商
     *
     * @param bo 招标供应商
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(CoTenderSupplierBo bo) {
        CoTenderSupplier add = MapstructUtils.convert(bo, CoTenderSupplier.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改招标供应商
     *
     * @param bo 招标供应商
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(CoTenderSupplierBo bo) {
        CoTenderSupplier update = MapstructUtils.convert(bo, CoTenderSupplier.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(CoTenderSupplier entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除招标供应商信息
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
