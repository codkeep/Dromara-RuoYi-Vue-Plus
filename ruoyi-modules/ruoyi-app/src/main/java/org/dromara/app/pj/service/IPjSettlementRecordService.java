package org.dromara.app.pj.service;

import org.dromara.app.pj.domain.vo.PjSettlementRecordVo;
import org.dromara.app.pj.domain.bo.PjSettlementRecordBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 项目结算记录Service接口
 *
 * @author Lion Li
 * @date 2026-04-15
 */
public interface IPjSettlementRecordService {

    /**
     * 查询项目结算记录
     *
     * @param id 主键
     * @return 项目结算记录
     */
    PjSettlementRecordVo queryById(Long id);

    /**
     * 分页查询项目结算记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 项目结算记录分页列表
     */
    TableDataInfo<PjSettlementRecordVo> queryPageList(PjSettlementRecordBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的项目结算记录列表
     *
     * @param bo 查询条件
     * @return 项目结算记录列表
     */
    List<PjSettlementRecordVo> queryList(PjSettlementRecordBo bo);

    /**
     * 新增项目结算记录
     *
     * @param bo 项目结算记录
     * @return 是否新增成功
     */
    Boolean insertByBo(PjSettlementRecordBo bo);

    /**
     * 修改项目结算记录
     *
     * @param bo 项目结算记录
     * @return 是否修改成功
     */
    Boolean updateByBo(PjSettlementRecordBo bo);

    /**
     * 校验并批量删除项目结算记录信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
