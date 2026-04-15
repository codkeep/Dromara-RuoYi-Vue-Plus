package org.dromara.app.pj.service;

import org.dromara.app.pj.domain.vo.PjConstructionLogVo;
import org.dromara.app.pj.domain.bo.PjConstructionLogBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 施工日志Service接口
 *
 * @author Lion Li
 * @date 2026-04-15
 */
public interface IPjConstructionLogService {

    /**
     * 查询施工日志
     *
     * @param id 主键
     * @return 施工日志
     */
    PjConstructionLogVo queryById(Long id);

    /**
     * 分页查询施工日志列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 施工日志分页列表
     */
    TableDataInfo<PjConstructionLogVo> queryPageList(PjConstructionLogBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的施工日志列表
     *
     * @param bo 查询条件
     * @return 施工日志列表
     */
    List<PjConstructionLogVo> queryList(PjConstructionLogBo bo);

    /**
     * 新增施工日志
     *
     * @param bo 施工日志
     * @return 是否新增成功
     */
    Boolean insertByBo(PjConstructionLogBo bo);

    /**
     * 修改施工日志
     *
     * @param bo 施工日志
     * @return 是否修改成功
     */
    Boolean updateByBo(PjConstructionLogBo bo);

    /**
     * 校验并批量删除施工日志信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
