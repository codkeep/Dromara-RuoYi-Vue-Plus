package org.dromara.app.pj.service;

import org.dromara.app.pj.domain.vo.PjSettlementContractVo;
import org.dromara.app.pj.domain.bo.PjSettlementContractBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 结算关联合同Service接口
 *
 * @author Lion Li
 * @date 2026-04-15
 */
public interface IPjSettlementContractService {

    /**
     * 查询结算关联合同
     *
     * @param id 主键
     * @return 结算关联合同
     */
    PjSettlementContractVo queryById(Long id);

    /**
     * 分页查询结算关联合同列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 结算关联合同分页列表
     */
    TableDataInfo<PjSettlementContractVo> queryPageList(PjSettlementContractBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的结算关联合同列表
     *
     * @param bo 查询条件
     * @return 结算关联合同列表
     */
    List<PjSettlementContractVo> queryList(PjSettlementContractBo bo);

    /**
     * 新增结算关联合同
     *
     * @param bo 结算关联合同
     * @return 是否新增成功
     */
    Boolean insertByBo(PjSettlementContractBo bo);

    /**
     * 修改结算关联合同
     *
     * @param bo 结算关联合同
     * @return 是否修改成功
     */
    Boolean updateByBo(PjSettlementContractBo bo);

    /**
     * 校验并批量删除结算关联合同信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
