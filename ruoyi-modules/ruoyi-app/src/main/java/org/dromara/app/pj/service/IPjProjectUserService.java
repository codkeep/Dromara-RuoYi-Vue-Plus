package org.dromara.app.pj.service;

import org.dromara.app.pj.domain.vo.PjProjectUserVo;
import org.dromara.app.pj.domain.bo.PjProjectUserBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 项目用户Service接口
 *
 * @author Lion Li
 * @date 2026-04-15
 */
public interface IPjProjectUserService {

    /**
     * 查询项目用户
     *
     * @param id 主键
     * @return 项目用户
     */
    PjProjectUserVo queryById(Long id);

    /**
     * 分页查询项目用户列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 项目用户分页列表
     */
    TableDataInfo<PjProjectUserVo> queryPageList(PjProjectUserBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的项目用户列表
     *
     * @param bo 查询条件
     * @return 项目用户列表
     */
    List<PjProjectUserVo> queryList(PjProjectUserBo bo);

    /**
     * 新增项目用户
     *
     * @param bo 项目用户
     * @return 是否新增成功
     */
    Boolean insertByBo(PjProjectUserBo bo);

    /**
     * 修改项目用户
     *
     * @param bo 项目用户
     * @return 是否修改成功
     */
    Boolean updateByBo(PjProjectUserBo bo);

    /**
     * 校验并批量删除项目用户信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
