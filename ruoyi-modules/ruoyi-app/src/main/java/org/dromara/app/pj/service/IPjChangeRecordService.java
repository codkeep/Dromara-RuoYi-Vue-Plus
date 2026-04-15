package org.dromara.app.pj.service;

import org.dromara.app.pj.domain.vo.PjChangeRecordVo;
import org.dromara.app.pj.domain.bo.PjChangeRecordBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 项目变更记录Service接口
 *
 * @author Lion Li
 * @date 2026-04-15
 */
public interface IPjChangeRecordService {

    /**
     * 查询项目变更记录
     *
     * @param id 主键
     * @return 项目变更记录
     */
    PjChangeRecordVo queryById(Long id);

    /**
     * 分页查询项目变更记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 项目变更记录分页列表
     */
    TableDataInfo<PjChangeRecordVo> queryPageList(PjChangeRecordBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的项目变更记录列表
     *
     * @param bo 查询条件
     * @return 项目变更记录列表
     */
    List<PjChangeRecordVo> queryList(PjChangeRecordBo bo);

    /**
     * 新增项目变更记录
     *
     * @param bo 项目变更记录
     * @return 是否新增成功
     */
    Boolean insertByBo(PjChangeRecordBo bo);

    /**
     * 修改项目变更记录
     *
     * @param bo 项目变更记录
     * @return 是否修改成功
     */
    Boolean updateByBo(PjChangeRecordBo bo);

    /**
     * 校验并批量删除项目变更记录信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
