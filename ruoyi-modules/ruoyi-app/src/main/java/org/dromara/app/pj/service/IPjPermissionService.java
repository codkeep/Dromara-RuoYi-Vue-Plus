package org.dromara.app.pj.service;

import org.dromara.app.pj.domain.vo.PjPermissionVo;
import org.dromara.app.pj.domain.bo.PjPermissionBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 项目权限Service接口
 *
 * @author Lion Li
 * @date 2026-04-15
 */
public interface IPjPermissionService {

    /**
     * 查询项目权限
     *
     * @param id 主键
     * @return 项目权限
     */
    PjPermissionVo queryById(Long id);

    /**
     * 分页查询项目权限列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 项目权限分页列表
     */
    TableDataInfo<PjPermissionVo> queryPageList(PjPermissionBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的项目权限列表
     *
     * @param bo 查询条件
     * @return 项目权限列表
     */
    List<PjPermissionVo> queryList(PjPermissionBo bo);

    /**
     * 新增项目权限
     *
     * @param bo 项目权限
     * @return 是否新增成功
     */
    Boolean insertByBo(PjPermissionBo bo);

    /**
     * 修改项目权限
     *
     * @param bo 项目权限
     * @return 是否修改成功
     */
    Boolean updateByBo(PjPermissionBo bo);

    /**
     * 校验并批量删除项目权限信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
