package org.dromara.app.pj.service;

import org.dromara.app.pj.domain.vo.PjProjectProgressVo;
import org.dromara.app.pj.domain.bo.PjProjectProgressBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 项目进度Service接口
 *
 * @author Lion Li
 * @date 2026-04-15
 */
public interface IPjProjectProgressService {

    /**
     * 查询项目进度
     *
     * @param id 主键
     * @return 项目进度
     */
    PjProjectProgressVo queryById(Long id);

    /**
     * 分页查询项目进度列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 项目进度分页列表
     */
    TableDataInfo<PjProjectProgressVo> queryPageList(PjProjectProgressBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的项目进度列表
     *
     * @param bo 查询条件
     * @return 项目进度列表
     */
    List<PjProjectProgressVo> queryList(PjProjectProgressBo bo);

    /**
     * 新增项目进度
     *
     * @param bo 项目进度
     * @return 是否新增成功
     */
    Boolean insertByBo(PjProjectProgressBo bo);

    /**
     * 修改项目进度
     *
     * @param bo 项目进度
     * @return 是否修改成功
     */
    Boolean updateByBo(PjProjectProgressBo bo);

    /**
     * 校验并批量删除项目进度信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
