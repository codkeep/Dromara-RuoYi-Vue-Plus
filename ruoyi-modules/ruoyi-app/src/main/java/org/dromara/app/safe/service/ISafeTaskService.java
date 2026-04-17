package org.dromara.app.safe.service;

import org.dromara.app.safe.domain.vo.SafeTaskVo;
import org.dromara.app.safe.domain.vo.SafeTaskHistoryVo;
import org.dromara.app.safe.domain.bo.SafeTaskBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 安全任务主Service接口
 *
 * @author Lion Li
 * @date 2026-04-15
 */
public interface ISafeTaskService {

    /**
     * 查询安全任务主
     *
     * @param id 主键
     * @return 安全任务主
     */
    SafeTaskVo queryById(Long id);

    /**
     * 查询安全任务主历史
     *
     * @param id 主键
     * @return 安全任务主历史
     */
    SafeTaskHistoryVo queryHistoryById(Long id);

    /**
     * 分页查询安全任务主列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 安全任务主分页列表
     */
    TableDataInfo<SafeTaskVo> queryPageList(SafeTaskBo bo, PageQuery pageQuery);

    /**
     * 分页查询安全任务主历史列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 安全任务主历史分页列表
     */
    TableDataInfo<SafeTaskHistoryVo> queryHistoryPageList(SafeTaskBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的安全任务主列表
     *
     * @param bo 查询条件
     * @return 安全任务主列表
     */
    List<SafeTaskVo> queryList(SafeTaskBo bo);

    /**
     * 新增安全任务主
     *
     * @param bo 安全任务主
     * @return 是否新增成功
     */
    Boolean insertByBo(SafeTaskBo bo);

    /**
     * 修改安全任务主
     *
     * @param bo 安全任务主
     * @return 是否修改成功
     */
    Boolean updateByBo(SafeTaskBo bo);

    /**
     * 按年份归档安全任务
     *
     * @param year 归档年份
     * @return 是否成功
     */
    Boolean archiveByYear(Integer year);

    /**
     * 校验并批量删除安全任务主信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
