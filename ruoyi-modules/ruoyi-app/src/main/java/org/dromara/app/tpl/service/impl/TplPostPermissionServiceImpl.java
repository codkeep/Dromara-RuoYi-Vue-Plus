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
import org.dromara.app.tpl.domain.bo.TplPostPermissionBo;
import org.dromara.app.tpl.domain.vo.TplPostPermissionVo;
import org.dromara.app.tpl.domain.TplPostPermission;
import org.dromara.app.tpl.mapper.TplPostPermissionMapper;
import org.dromara.app.tpl.service.ITplPostPermissionService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 模板岗位权限Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-14
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class TplPostPermissionServiceImpl implements ITplPostPermissionService {

    private final TplPostPermissionMapper baseMapper;

    /**
     * 查询模板岗位权限
     *
     * @param id 主键
     * @return 模板岗位权限
     */
    @Override
    public TplPostPermissionVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询模板岗位权限列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 模板岗位权限分页列表
     */
    @Override
    public TableDataInfo<TplPostPermissionVo> queryPageList(TplPostPermissionBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<TplPostPermission> lqw = buildQueryWrapper(bo);
        Page<TplPostPermissionVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的模板岗位权限列表
     *
     * @param bo 查询条件
     * @return 模板岗位权限列表
     */
    @Override
    public List<TplPostPermissionVo> queryList(TplPostPermissionBo bo) {
        LambdaQueryWrapper<TplPostPermission> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<TplPostPermission> buildQueryWrapper(TplPostPermissionBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<TplPostPermission> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(TplPostPermission::getId);
        lqw.eq(bo.getPostId() != null, TplPostPermission::getPostId, bo.getPostId());
        lqw.eq(bo.getPermissionId() != null, TplPostPermission::getPermissionId, bo.getPermissionId());
        lqw.eq(bo.getState() != null, TplPostPermission::getState, bo.getState());
        lqw.eq(bo.getCreateUser() != null, TplPostPermission::getCreateUser, bo.getCreateUser());
        lqw.eq(bo.getUpdateUser() != null, TplPostPermission::getUpdateUser, bo.getUpdateUser());
        return lqw;
    }

    /**
     * 新增模板岗位权限
     *
     * @param bo 模板岗位权限
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(TplPostPermissionBo bo) {
        TplPostPermission add = MapstructUtils.convert(bo, TplPostPermission.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改模板岗位权限
     *
     * @param bo 模板岗位权限
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(TplPostPermissionBo bo) {
        TplPostPermission update = MapstructUtils.convert(bo, TplPostPermission.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(TplPostPermission entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除模板岗位权限信息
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
