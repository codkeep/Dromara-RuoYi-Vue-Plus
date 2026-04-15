package org.dromara.app.pj.service;

import org.dromara.app.pj.domain.vo.PjTaskRecordVo;
import org.dromara.app.pj.domain.bo.PjTaskRecordBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 任务处理记录Service接口
 *
 * @author Lion Li
 * @date 2026-04-15
 */
public interface IPjTaskRecordService {

    /**
     * 查询任务处理记录
     *
     * @param id 主键
     * @return 任务处理记录
     */
    PjTaskRecordVo queryById(Long id);

    /**
     * 分页查询任务处理记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 任务处理记录分页列表
     */
    TableDataInfo<PjTaskRecordVo> queryPageList(PjTaskRecordBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的任务处理记录列表
     *
     * @param bo 查询条件
     * @return 任务处理记录列表
     */
    List<PjTaskRecordVo> queryList(PjTaskRecordBo bo);

    /**
     * 新增任务处理记录
     *
     * @param bo 任务处理记录
     * @return 是否新增成功
     */
    Boolean insertByBo(PjTaskRecordBo bo);

    /**
     * 修改任务处理记录
     *
     * @param bo 任务处理记录
     * @return 是否修改成功
     */
    Boolean updateByBo(PjTaskRecordBo bo);

    /**
     * 校验并批量删除任务处理记录信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
