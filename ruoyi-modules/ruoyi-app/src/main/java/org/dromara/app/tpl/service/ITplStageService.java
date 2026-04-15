package org.dromara.app.tpl.service;

import org.dromara.app.tpl.domain.vo.TplStageVo;
import org.dromara.app.tpl.domain.bo.TplStageBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 模板阶段Service接口
 *
 * @author Lion Li
 * @date 2026-04-14
 */
public interface ITplStageService {

    /**
     * 查询模板阶段
     *
     * @param id 主键
     * @return 模板阶段
     */
    TplStageVo queryById(Long id);

    /**
     * 分页查询模板阶段列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 模板阶段分页列表
     */
    TableDataInfo<TplStageVo> queryPageList(TplStageBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的模板阶段列表
     *
     * @param bo 查询条件
     * @return 模板阶段列表
     */
    List<TplStageVo> queryList(TplStageBo bo);

    /**
     * 新增模板阶段
     *
     * @param bo 模板阶段
     * @return 是否新增成功
     */
    Boolean insertByBo(TplStageBo bo);

    /**
     * 修改模板阶段
     *
     * @param bo 模板阶段
     * @return 是否修改成功
     */
    Boolean updateByBo(TplStageBo bo);

    /**
     * 校验并批量删除模板阶段信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
