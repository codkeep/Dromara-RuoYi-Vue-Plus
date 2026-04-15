package org.dromara.app.pj.service;

import org.dromara.app.pj.domain.vo.PjTaskRoleVo;
import org.dromara.app.pj.domain.bo.PjTaskRoleBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 任务角色Service接口
 *
 * @author Lion Li
 * @date 2026-04-15
 */
public interface IPjTaskRoleService {

    /**
     * 查询任务角色
     *
     * @param id 主键
     * @return 任务角色
     */
    PjTaskRoleVo queryById(Long id);

    /**
     * 分页查询任务角色列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 任务角色分页列表
     */
    TableDataInfo<PjTaskRoleVo> queryPageList(PjTaskRoleBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的任务角色列表
     *
     * @param bo 查询条件
     * @return 任务角色列表
     */
    List<PjTaskRoleVo> queryList(PjTaskRoleBo bo);

    /**
     * 新增任务角色
     *
     * @param bo 任务角色
     * @return 是否新增成功
     */
    Boolean insertByBo(PjTaskRoleBo bo);

    /**
     * 修改任务角色
     *
     * @param bo 任务角色
     * @return 是否修改成功
     */
    Boolean updateByBo(PjTaskRoleBo bo);

    /**
     * 校验并批量删除任务角色信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
