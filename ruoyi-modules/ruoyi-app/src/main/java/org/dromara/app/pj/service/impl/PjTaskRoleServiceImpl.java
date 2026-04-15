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
import org.dromara.app.pj.domain.bo.PjTaskRoleBo;
import org.dromara.app.pj.domain.vo.PjTaskRoleVo;
import org.dromara.app.pj.domain.PjTaskRole;
import org.dromara.app.pj.mapper.PjTaskRoleMapper;
import org.dromara.app.pj.service.IPjTaskRoleService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 任务角色Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class PjTaskRoleServiceImpl implements IPjTaskRoleService {

    private final PjTaskRoleMapper baseMapper;

    /**
     * 查询任务角色
     *
     * @param id 主键
     * @return 任务角色
     */
    @Override
    public PjTaskRoleVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询任务角色列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 任务角色分页列表
     */
    @Override
    public TableDataInfo<PjTaskRoleVo> queryPageList(PjTaskRoleBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PjTaskRole> lqw = buildQueryWrapper(bo);
        Page<PjTaskRoleVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的任务角色列表
     *
     * @param bo 查询条件
     * @return 任务角色列表
     */
    @Override
    public List<PjTaskRoleVo> queryList(PjTaskRoleBo bo) {
        LambdaQueryWrapper<PjTaskRole> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<PjTaskRole> buildQueryWrapper(PjTaskRoleBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PjTaskRole> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(PjTaskRole::getId);
        lqw.eq(bo.getTaskId() != null, PjTaskRole::getTaskId, bo.getTaskId());
        lqw.eq(bo.getRoleId() != null, PjTaskRole::getRoleId, bo.getRoleId());
        return lqw;
    }

    /**
     * 新增任务角色
     *
     * @param bo 任务角色
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(PjTaskRoleBo bo) {
        PjTaskRole add = MapstructUtils.convert(bo, PjTaskRole.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改任务角色
     *
     * @param bo 任务角色
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(PjTaskRoleBo bo) {
        PjTaskRole update = MapstructUtils.convert(bo, PjTaskRole.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PjTaskRole entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除任务角色信息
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
