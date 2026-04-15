package org.dromara.app.tpl.service.impl;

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
import org.dromara.app.tpl.domain.bo.TplTypeBo;
import org.dromara.app.tpl.domain.vo.TplTypeVo;
import org.dromara.app.tpl.domain.TplType;
import org.dromara.app.tpl.mapper.TplTypeMapper;
import org.dromara.app.tpl.service.ITplTypeService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 模板类型Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-14
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class TplTypeServiceImpl implements ITplTypeService {

    private final TplTypeMapper baseMapper;

    /**
     * 查询模板类型
     *
     * @param id 主键
     * @return 模板类型
     */
    @Override
    public TplTypeVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询模板类型列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 模板类型分页列表
     */
    @Override
    public TableDataInfo<TplTypeVo> queryPageList(TplTypeBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<TplType> lqw = buildQueryWrapper(bo);
        Page<TplTypeVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的模板类型列表
     *
     * @param bo 查询条件
     * @return 模板类型列表
     */
    @Override
    public List<TplTypeVo> queryList(TplTypeBo bo) {
        LambdaQueryWrapper<TplType> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<TplType> buildQueryWrapper(TplTypeBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<TplType> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(TplType::getId);
        lqw.like(StringUtils.isNotBlank(bo.getTypeName()), TplType::getTypeName, bo.getTypeName());
        lqw.eq(StringUtils.isNotBlank(bo.getConfigCode()), TplType::getConfigCode, bo.getConfigCode());
        lqw.eq(bo.getStatus() != null, TplType::getStatus, bo.getStatus());
        return lqw;
    }

    /**
     * 新增模板类型
     *
     * @param bo 模板类型
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(TplTypeBo bo) {
        TplType add = MapstructUtils.convert(bo, TplType.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改模板类型
     *
     * @param bo 模板类型
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(TplTypeBo bo) {
        TplType update = MapstructUtils.convert(bo, TplType.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(TplType entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除模板类型信息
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
