package org.dromara.app.pj.service;

import org.dromara.app.pj.domain.vo.PjTaskVo;
import org.dromara.app.pj.domain.bo.PjTaskBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 任务主Service接口
 *
 * @author Lion Li
 * @date 2026-04-15
 */
public interface IPjTaskService {

    /**
     * 查询任务主
     *
     * @param id 主键
     * @return 任务主
     */
    PjTaskVo queryById(Long id);

    /**
     * 分页查询任务主列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 任务主分页列表
     */
    TableDataInfo<PjTaskVo> queryPageList(PjTaskBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的任务主列表
     *
     * @param bo 查询条件
     * @return 任务主列表
     */
    List<PjTaskVo> queryList(PjTaskBo bo);

    /**
     * 新增任务主
     *
     * @param bo 任务主
     * @return 是否新增成功
     */
    Boolean insertByBo(PjTaskBo bo);

    /**
     * 修改任务主
     *
     * @param bo 任务主
     * @return 是否修改成功
     */
    Boolean updateByBo(PjTaskBo bo);

    /**
     * 校验并批量删除任务主信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
