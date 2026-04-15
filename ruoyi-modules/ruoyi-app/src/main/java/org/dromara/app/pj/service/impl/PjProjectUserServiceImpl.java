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
import org.dromara.app.pj.domain.bo.PjProjectUserBo;
import org.dromara.app.pj.domain.vo.PjProjectUserVo;
import org.dromara.app.pj.domain.PjProjectUser;
import org.dromara.app.pj.mapper.PjProjectUserMapper;
import org.dromara.app.pj.service.IPjProjectUserService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 项目用户Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class PjProjectUserServiceImpl implements IPjProjectUserService {

    private final PjProjectUserMapper baseMapper;

    /**
     * 查询项目用户
     *
     * @param id 主键
     * @return 项目用户
     */
    @Override
    public PjProjectUserVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询项目用户列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 项目用户分页列表
     */
    @Override
    public TableDataInfo<PjProjectUserVo> queryPageList(PjProjectUserBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PjProjectUser> lqw = buildQueryWrapper(bo);
        Page<PjProjectUserVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的项目用户列表
     *
     * @param bo 查询条件
     * @return 项目用户列表
     */
    @Override
    public List<PjProjectUserVo> queryList(PjProjectUserBo bo) {
        LambdaQueryWrapper<PjProjectUser> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<PjProjectUser> buildQueryWrapper(PjProjectUserBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PjProjectUser> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(PjProjectUser::getId);
        lqw.eq(bo.getProjectId() != null, PjProjectUser::getProjectId, bo.getProjectId());
        lqw.eq(bo.getUserId() != null, PjProjectUser::getUserId, bo.getUserId());
        lqw.eq(StringUtils.isNotBlank(bo.getType()), PjProjectUser::getType, bo.getType());
        lqw.like(StringUtils.isNotBlank(bo.getName()), PjProjectUser::getName, bo.getName());
        lqw.eq(StringUtils.isNotBlank(bo.getIdCardNo()), PjProjectUser::getIdCardNo, bo.getIdCardNo());
        lqw.eq(bo.getDeptId() != null, PjProjectUser::getDeptId, bo.getDeptId());
        lqw.eq(StringUtils.isNotBlank(bo.getMobile()), PjProjectUser::getMobile, bo.getMobile());
        lqw.eq(bo.getEntryTime() != null, PjProjectUser::getEntryTime, bo.getEntryTime());
        lqw.eq(bo.getExitTime() != null, PjProjectUser::getExitTime, bo.getExitTime());
        lqw.eq(StringUtils.isNotBlank(bo.getEmail()), PjProjectUser::getEmail, bo.getEmail());
        lqw.eq(StringUtils.isNotBlank(bo.getCompany()), PjProjectUser::getCompany, bo.getCompany());
        lqw.eq(bo.getIsAccount() != null, PjProjectUser::getIsAccount, bo.getIsAccount());
        lqw.like(StringUtils.isNotBlank(bo.getUserName()), PjProjectUser::getUserName, bo.getUserName());
        lqw.eq(StringUtils.isNotBlank(bo.getPassword()), PjProjectUser::getPassword, bo.getPassword());
        lqw.eq(bo.getPostId() != null, PjProjectUser::getPostId, bo.getPostId());
        lqw.eq(bo.getState() != null, PjProjectUser::getState, bo.getState());
        lqw.eq(bo.getCreateUser() != null, PjProjectUser::getCreateUser, bo.getCreateUser());
        lqw.eq(bo.getUpdateUser() != null, PjProjectUser::getUpdateUser, bo.getUpdateUser());
        return lqw;
    }

    /**
     * 新增项目用户
     *
     * @param bo 项目用户
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(PjProjectUserBo bo) {
        PjProjectUser add = MapstructUtils.convert(bo, PjProjectUser.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改项目用户
     *
     * @param bo 项目用户
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(PjProjectUserBo bo) {
        PjProjectUser update = MapstructUtils.convert(bo, PjProjectUser.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PjProjectUser entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除项目用户信息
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
