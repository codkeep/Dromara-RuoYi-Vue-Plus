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
import org.dromara.app.pj.domain.bo.PjTaskUserBo;
import org.dromara.app.pj.domain.vo.PjTaskUserVo;
import org.dromara.app.pj.domain.PjTaskUser;
import org.dromara.app.pj.mapper.PjTaskUserMapper;
import org.dromara.app.pj.service.IPjTaskUserService;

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
public class PjTaskUserServiceImpl implements IPjTaskUserService {

    private final PjTaskUserMapper baseMapper;

    /**
     * 查询任务角色
     *
     * @param id 主键
     * @return 任务角色
     */
    @Override
    public PjTaskUserVo queryById(Long id){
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
    public TableDataInfo<PjTaskUserVo> queryPageList(PjTaskUserBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PjTaskUser> lqw = buildQueryWrapper(bo);
        Page<PjTaskUserVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的任务角色列表
     *
     * @param bo 查询条件
     * @return 任务角色列表
     */
    @Override
    public List<PjTaskUserVo> queryList(PjTaskUserBo bo) {
        LambdaQueryWrapper<PjTaskUser> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<PjTaskUser> buildQueryWrapper(PjTaskUserBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PjTaskUser> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(PjTaskUser::getId);
        lqw.eq(bo.getTaskId() != null, PjTaskUser::getTaskId, bo.getTaskId());
        lqw.eq(bo.getUserId() != null, PjTaskUser::getUserId, bo.getUserId());
        return lqw;
    }

    /**
     * 新增任务角色
     *
     * @param bo 任务角色
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(PjTaskUserBo bo) {
        PjTaskUser add = MapstructUtils.convert(bo, PjTaskUser.class);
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
    public Boolean updateByBo(PjTaskUserBo bo) {
        PjTaskUser update = MapstructUtils.convert(bo, PjTaskUser.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PjTaskUser entity){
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
