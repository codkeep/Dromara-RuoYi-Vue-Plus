package org.dromara.app.co.service;

import org.dromara.app.co.domain.vo.CoContractPaymentRecordVo;
import org.dromara.app.co.domain.bo.CoContractPaymentRecordBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 合同收付款记录Service接口
 *
 * @author Lion Li
 * @date 2026-04-15
 */
public interface ICoContractPaymentRecordService {

    /**
     * 查询合同收付款记录
     *
     * @param id 主键
     * @return 合同收付款记录
     */
    CoContractPaymentRecordVo queryById(Long id);

    /**
     * 分页查询合同收付款记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 合同收付款记录分页列表
     */
    TableDataInfo<CoContractPaymentRecordVo> queryPageList(CoContractPaymentRecordBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的合同收付款记录列表
     *
     * @param bo 查询条件
     * @return 合同收付款记录列表
     */
    List<CoContractPaymentRecordVo> queryList(CoContractPaymentRecordBo bo);

    /**
     * 新增合同收付款记录
     *
     * @param bo 合同收付款记录
     * @return 是否新增成功
     */
    Boolean insertByBo(CoContractPaymentRecordBo bo);

    /**
     * 修改合同收付款记录
     *
     * @param bo 合同收付款记录
     * @return 是否修改成功
     */
    Boolean updateByBo(CoContractPaymentRecordBo bo);

    /**
     * 校验并批量删除合同收付款记录信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
