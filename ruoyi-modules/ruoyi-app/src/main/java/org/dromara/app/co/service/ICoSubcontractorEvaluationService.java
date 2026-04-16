package org.dromara.app.co.service;

import org.dromara.app.co.domain.vo.CoSubcontractorEvaluationVo;
import org.dromara.app.co.domain.bo.CoSubcontractorEvaluationBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 分包商综合评价Service接口
 *
 * @author Lion Li
 * @date 2026-04-15
 */
public interface ICoSubcontractorEvaluationService {

    /**
     * 查询分包商综合评价
     *
     * @param id 主键
     * @return 分包商综合评价
     */
    CoSubcontractorEvaluationVo queryById(Long id);

    /**
     * 分页查询分包商综合评价列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 分包商综合评价分页列表
     */
    TableDataInfo<CoSubcontractorEvaluationVo> queryPageList(CoSubcontractorEvaluationBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的分包商综合评价列表
     *
     * @param bo 查询条件
     * @return 分包商综合评价列表
     */
    List<CoSubcontractorEvaluationVo> queryList(CoSubcontractorEvaluationBo bo);

    /**
     * 新增分包商综合评价
     *
     * @param bo 分包商综合评价
     * @return 是否新增成功
     */
    Boolean insertByBo(CoSubcontractorEvaluationBo bo);

    /**
     * 修改分包商综合评价
     *
     * @param bo 分包商综合评价
     * @return 是否修改成功
     */
    Boolean updateByBo(CoSubcontractorEvaluationBo bo);

    /**
     * 校验并批量删除分包商综合评价信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
