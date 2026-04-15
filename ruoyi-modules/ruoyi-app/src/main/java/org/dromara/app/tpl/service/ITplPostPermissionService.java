package org.dromara.app.tpl.service;

import org.dromara.app.tpl.domain.vo.TplPostPermissionVo;
import org.dromara.app.tpl.domain.bo.TplPostPermissionBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 模板岗位权限Service接口
 *
 * @author Lion Li
 * @date 2026-04-14
 */
public interface ITplPostPermissionService {

    /**
     * 查询模板岗位权限
     *
     * @param id 主键
     * @return 模板岗位权限
     */
    TplPostPermissionVo queryById(Long id);

    /**
     * 分页查询模板岗位权限列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 模板岗位权限分页列表
     */
    TableDataInfo<TplPostPermissionVo> queryPageList(TplPostPermissionBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的模板岗位权限列表
     *
     * @param bo 查询条件
     * @return 模板岗位权限列表
     */
    List<TplPostPermissionVo> queryList(TplPostPermissionBo bo);

    /**
     * 新增模板岗位权限
     *
     * @param bo 模板岗位权限
     * @return 是否新增成功
     */
    Boolean insertByBo(TplPostPermissionBo bo);

    /**
     * 修改模板岗位权限
     *
     * @param bo 模板岗位权限
     * @return 是否修改成功
     */
    Boolean updateByBo(TplPostPermissionBo bo);

    /**
     * 校验并批量删除模板岗位权限信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
