package org.dromara.app.pj.service;

import org.dromara.app.pj.domain.vo.PjProjectVo;
import org.dromara.app.pj.domain.bo.PjProjectBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 项目信息Service接口
 *
 * @author Lion Li
 * @date 2026-04-15
 */
public interface IPjProjectService {

    /**
     * 查询项目信息
     *
     * @param id 主键
     * @return 项目信息
     */
    PjProjectVo queryById(Long id);

    /**
     * 分页查询项目信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 项目信息分页列表
     */
    TableDataInfo<PjProjectVo> queryPageList(PjProjectBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的项目信息列表
     *
     * @param bo 查询条件
     * @return 项目信息列表
     */
    List<PjProjectVo> queryList(PjProjectBo bo);

    /**
     * 新增项目信息
     *
     * @param bo 项目信息
     * @return 是否新增成功
     */
    Boolean insertByBo(PjProjectBo bo);

    /**
     * 修改项目信息
     *
     * @param bo 项目信息
     * @return 是否修改成功
     */
    Boolean updateByBo(PjProjectBo bo);

    /**
     * 校验并批量删除项目信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
