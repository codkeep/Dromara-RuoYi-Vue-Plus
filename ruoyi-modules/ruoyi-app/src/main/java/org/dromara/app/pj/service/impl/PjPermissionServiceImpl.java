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
import org.dromara.app.pj.domain.bo.PjPermissionBo;
import org.dromara.app.pj.domain.vo.PjPermissionVo;
import org.dromara.app.pj.domain.PjPermission;
import org.dromara.app.pj.mapper.PjPermissionMapper;
import org.dromara.app.pj.service.IPjPermissionService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 项目权限Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class PjPermissionServiceImpl implements IPjPermissionService {

    private final PjPermissionMapper baseMapper;

    /**
     * 查询项目权限
     *
     * @param id 主键
     * @return 项目权限
     */
    @Override
    public PjPermissionVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询项目权限列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 项目权限分页列表
     */
    @Override
    public TableDataInfo<PjPermissionVo> queryPageList(PjPermissionBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PjPermission> lqw = buildQueryWrapper(bo);
        Page<PjPermissionVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的项目权限列表
     *
     * @param bo 查询条件
     * @return 项目权限列表
     */
    @Override
    public List<PjPermissionVo> queryList(PjPermissionBo bo) {
        LambdaQueryWrapper<PjPermission> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<PjPermission> buildQueryWrapper(PjPermissionBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PjPermission> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(PjPermission::getId);
        lqw.like(StringUtils.isNotBlank(bo.getName()), PjPermission::getName, bo.getName());
        lqw.eq(StringUtils.isNotBlank(bo.getCode()), PjPermission::getCode, bo.getCode());
        lqw.eq(bo.getType() != null, PjPermission::getType, bo.getType());
        lqw.eq(bo.getStatus() != null, PjPermission::getStatus, bo.getStatus());
        return lqw;
    }

    /**
     * 新增项目权限
     *
     * @param bo 项目权限
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(PjPermissionBo bo) {
        PjPermission add = MapstructUtils.convert(bo, PjPermission.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改项目权限
     *
     * @param bo 项目权限
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(PjPermissionBo bo) {
        PjPermission update = MapstructUtils.convert(bo, PjPermission.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PjPermission entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除项目权限信息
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
