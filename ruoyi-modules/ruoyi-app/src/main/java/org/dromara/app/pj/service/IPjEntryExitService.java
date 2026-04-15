package org.dromara.app.pj.service;

import org.dromara.app.pj.domain.vo.PjEntryExitVo;
import org.dromara.app.pj.domain.bo.PjEntryExitBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 进出场记录Service接口
 *
 * @author Lion Li
 * @date 2026-04-15
 */
public interface IPjEntryExitService {

    /**
     * 查询进出场记录
     *
     * @param id 主键
     * @return 进出场记录
     */
    PjEntryExitVo queryById(Long id);

    /**
     * 分页查询进出场记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 进出场记录分页列表
     */
    TableDataInfo<PjEntryExitVo> queryPageList(PjEntryExitBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的进出场记录列表
     *
     * @param bo 查询条件
     * @return 进出场记录列表
     */
    List<PjEntryExitVo> queryList(PjEntryExitBo bo);

    /**
     * 新增进出场记录
     *
     * @param bo 进出场记录
     * @return 是否新增成功
     */
    Boolean insertByBo(PjEntryExitBo bo);

    /**
     * 修改进出场记录
     *
     * @param bo 进出场记录
     * @return 是否修改成功
     */
    Boolean updateByBo(PjEntryExitBo bo);

    /**
     * 校验并批量删除进出场记录信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
