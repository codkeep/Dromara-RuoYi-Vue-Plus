package org.dromara.app.tpl.service;

import org.dromara.app.tpl.domain.vo.TplTemplateVo;
import org.dromara.app.tpl.domain.bo.TplTemplateBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 模板Service接口
 *
 * @author Lion Li
 * @date 2026-04-14
 */
public interface ITplTemplateService {

    /**
     * 查询模板
     *
     * @param id 主键
     * @return 模板
     */
    TplTemplateVo queryById(Long id);

    /**
     * 分页查询模板列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 模板分页列表
     */
    TableDataInfo<TplTemplateVo> queryPageList(TplTemplateBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的模板列表
     *
     * @param bo 查询条件
     * @return 模板列表
     */
    List<TplTemplateVo> queryList(TplTemplateBo bo);

    /**
     * 新增模板
     *
     * @param bo 模板
     * @return 是否新增成功
     */
    Boolean insertByBo(TplTemplateBo bo);

    /**
     * 修改模板
     *
     * @param bo 模板
     * @return 是否修改成功
     */
    Boolean updateByBo(TplTemplateBo bo);

    /**
     * 校验并批量删除模板信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
