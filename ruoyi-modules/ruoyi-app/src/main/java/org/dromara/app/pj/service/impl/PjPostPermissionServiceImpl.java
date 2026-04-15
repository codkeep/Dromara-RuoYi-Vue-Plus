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
import org.dromara.app.pj.domain.bo.PjPostPermissionBo;
import org.dromara.app.pj.domain.vo.PjPostPermissionVo;
import org.dromara.app.pj.domain.PjPostPermission;
import org.dromara.app.pj.mapper.PjPostPermissionMapper;
import org.dromara.app.pj.service.IPjPostPermissionService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 模板岗位权限Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class PjPostPermissionServiceImpl implements IPjPostPermissionService {

    private final PjPostPermissionMapper baseMapper;

    /**
     * 查询模板岗位权限
     *
     * @param id 主键
     * @return 模板岗位权限
     */
    @Override
    public PjPostPermissionVo queryById(Long id){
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
    public TableDataInfo<PjPostPermissionVo> queryPageList(PjPostPermissionBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PjPostPermission> lqw = buildQueryWrapper(bo);
        Page<PjPostPermissionVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的模板岗位权限列表
     *
     * @param bo 查询条件
     * @return 模板岗位权限列表
     */
    @Override
    public List<PjPostPermissionVo> queryList(PjPostPermissionBo bo) {
        LambdaQueryWrapper<PjPostPermission> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<PjPostPermission> buildQueryWrapper(PjPostPermissionBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PjPostPermission> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(PjPostPermission::getId);
        lqw.eq(bo.getPostId() != null, PjPostPermission::getPostId, bo.getPostId());
        lqw.eq(bo.getPermissionId() != null, PjPostPermission::getPermissionId, bo.getPermissionId());
        return lqw;
    }

    /**
     * 新增模板岗位权限
     *
     * @param bo 模板岗位权限
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(PjPostPermissionBo bo) {
        PjPostPermission add = MapstructUtils.convert(bo, PjPostPermission.class);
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
    public Boolean updateByBo(PjPostPermissionBo bo) {
        PjPostPermission update = MapstructUtils.convert(bo, PjPostPermission.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PjPostPermission entity){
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
