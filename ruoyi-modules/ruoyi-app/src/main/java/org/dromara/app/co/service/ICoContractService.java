package org.dromara.app.co.service;

import org.dromara.app.co.domain.vo.CoContractVo;
import org.dromara.app.co.domain.vo.CoContractStatsVo;
import org.dromara.app.co.domain.bo.CoContractBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 公司合同Service接口
 *
 * @author Lion Li
 * @date 2026-04-15
 */
public interface ICoContractService {

    /**
     * 查询公司合同
     *
     * @param id 主键
     * @return 公司合同
     */
    CoContractVo queryById(Long id);

    /**
     * 分页查询公司合同列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 公司合同分页列表
     */
    TableDataInfo<CoContractVo> queryPageList(CoContractBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的公司合同列表
     *
     * @param bo 查询条件
     * @return 公司合同列表
     */
    List<CoContractVo> queryList(CoContractBo bo);

    /**
     * 查询合同统计信息
     *
     * @param bo 查询条件
     * @return 合同统计
     */
    CoContractStatsVo queryStats(CoContractBo bo);

    /**
     * 新增公司合同
     *
     * @param bo 公司合同
     * @return 是否新增成功
     */
    Boolean insertByBo(CoContractBo bo);

    /**
     * 修改公司合同
     *
     * @param bo 公司合同
     * @return 是否修改成功
     */
    Boolean updateByBo(CoContractBo bo);

    /**
     * 校验并批量删除公司合同信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
