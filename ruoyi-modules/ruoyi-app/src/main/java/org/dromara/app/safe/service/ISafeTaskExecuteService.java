package org.dromara.app.safe.service;

import org.dromara.app.safe.domain.vo.SafeTaskExecuteVo;
import org.dromara.app.safe.domain.vo.SafeTaskExecuteHistoryVo;
import org.dromara.app.safe.domain.bo.SafeTaskExecuteBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 安全任务执行记录Service接口
 *
 * @author Lion Li
 * @date 2026-04-15
 */
public interface ISafeTaskExecuteService {

    /**
     * 查询安全任务执行记录
     *
     * @param id 主键
     * @return 安全任务执行记录
     */
    SafeTaskExecuteVo queryById(Long id);

    /**
     * 分页查询安全任务执行记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 安全任务执行记录分页列表
     */
    TableDataInfo<SafeTaskExecuteVo> queryPageList(SafeTaskExecuteBo bo, PageQuery pageQuery);

    /**
     * 分页查询安全任务执行记录历史列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 安全任务执行记录历史分页列表
     */
    TableDataInfo<SafeTaskExecuteHistoryVo> queryHistoryPageList(SafeTaskExecuteBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的安全任务执行记录列表
     *
     * @param bo 查询条件
     * @return 安全任务执行记录列表
     */
    List<SafeTaskExecuteVo> queryList(SafeTaskExecuteBo bo);

    /**
     * 新增安全任务执行记录
     *
     * @param bo 安全任务执行记录
     * @return 是否新增成功
     */
    Boolean insertByBo(SafeTaskExecuteBo bo);

    /**
     * 修改安全任务执行记录
     *
     * @param bo 安全任务执行记录
     * @return 是否修改成功
     */
    Boolean updateByBo(SafeTaskExecuteBo bo);

    /**
     * 校验并批量删除安全任务执行记录信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
