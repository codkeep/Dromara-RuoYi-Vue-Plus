package org.dromara.app.tpl.service;

import org.dromara.app.tpl.domain.vo.TplTypeVo;
import org.dromara.app.tpl.domain.bo.TplTypeBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 模板类型Service接口
 *
 * @author Lion Li
 * @date 2026-04-14
 */
public interface ITplTypeService {

    /**
     * 查询模板类型
     *
     * @param id 主键
     * @return 模板类型
     */
    TplTypeVo queryById(Long id);

    /**
     * 分页查询模板类型列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 模板类型分页列表
     */
    TableDataInfo<TplTypeVo> queryPageList(TplTypeBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的模板类型列表
     *
     * @param bo 查询条件
     * @return 模板类型列表
     */
    List<TplTypeVo> queryList(TplTypeBo bo);

    /**
     * 新增模板类型
     *
     * @param bo 模板类型
     * @return 是否新增成功
     */
    Boolean insertByBo(TplTypeBo bo);

    /**
     * 修改模板类型
     *
     * @param bo 模板类型
     * @return 是否修改成功
     */
    Boolean updateByBo(TplTypeBo bo);

    /**
     * 校验并批量删除模板类型信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
