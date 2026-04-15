package org.dromara.app.tpl.service;

import org.dromara.app.tpl.domain.vo.TplFolderVo;
import org.dromara.app.tpl.domain.bo.TplFolderBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 模板文件夹Service接口
 *
 * @author Lion Li
 * @date 2026-04-14
 */
public interface ITplFolderService {

    /**
     * 查询模板文件夹
     *
     * @param id 主键
     * @return 模板文件夹
     */
    TplFolderVo queryById(Long id);

    /**
     * 分页查询模板文件夹列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 模板文件夹分页列表
     */
    TableDataInfo<TplFolderVo> queryPageList(TplFolderBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的模板文件夹列表
     *
     * @param bo 查询条件
     * @return 模板文件夹列表
     */
    List<TplFolderVo> queryList(TplFolderBo bo);

    /**
     * 新增模板文件夹
     *
     * @param bo 模板文件夹
     * @return 是否新增成功
     */
    Boolean insertByBo(TplFolderBo bo);

    /**
     * 修改模板文件夹
     *
     * @param bo 模板文件夹
     * @return 是否修改成功
     */
    Boolean updateByBo(TplFolderBo bo);

    /**
     * 校验并批量删除模板文件夹信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
