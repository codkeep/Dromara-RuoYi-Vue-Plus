package org.dromara.app.tpl.service;

import org.dromara.app.tpl.domain.vo.TplTaskVo;
import org.dromara.app.tpl.domain.bo.TplTaskBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 模板任务Service接口
 *
 * @author Lion Li
 * @date 2026-04-14
 */
public interface ITplTaskService {

    /**
     * 查询模板任务
     *
     * @param id 主键
     * @return 模板任务
     */
    TplTaskVo queryById(Long id);

    /**
     * 分页查询模板任务列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 模板任务分页列表
     */
    TableDataInfo<TplTaskVo> queryPageList(TplTaskBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的模板任务列表
     *
     * @param bo 查询条件
     * @return 模板任务列表
     */
    List<TplTaskVo> queryList(TplTaskBo bo);

    /**
     * 新增模板任务
     *
     * @param bo 模板任务
     * @return 是否新增成功
     */
    Boolean insertByBo(TplTaskBo bo);

    /**
     * 修改模板任务
     *
     * @param bo 模板任务
     * @return 是否修改成功
     */
    Boolean updateByBo(TplTaskBo bo);

    /**
     * 校验并批量删除模板任务信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
