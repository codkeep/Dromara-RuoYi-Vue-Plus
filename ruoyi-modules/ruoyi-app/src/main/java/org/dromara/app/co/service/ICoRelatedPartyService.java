package org.dromara.app.co.service;

import org.dromara.app.co.domain.vo.CoRelatedPartyVo;
import org.dromara.app.co.domain.bo.CoRelatedPartyBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 相关方信息Service接口
 *
 * @author Lion Li
 * @date 2026-04-15
 */
public interface ICoRelatedPartyService {

    /**
     * 查询相关方信息
     *
     * @param id 主键
     * @return 相关方信息
     */
    CoRelatedPartyVo queryById(Long id);

    /**
     * 分页查询相关方信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 相关方信息分页列表
     */
    TableDataInfo<CoRelatedPartyVo> queryPageList(CoRelatedPartyBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的相关方信息列表
     *
     * @param bo 查询条件
     * @return 相关方信息列表
     */
    List<CoRelatedPartyVo> queryList(CoRelatedPartyBo bo);

    /**
     * 新增相关方信息
     *
     * @param bo 相关方信息
     * @return 是否新增成功
     */
    Boolean insertByBo(CoRelatedPartyBo bo);

    /**
     * 修改相关方信息
     *
     * @param bo 相关方信息
     * @return 是否修改成功
     */
    Boolean updateByBo(CoRelatedPartyBo bo);

    /**
     * 校验并批量删除相关方信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /**
     * 首页统计：各企业类型数量及总数
     */
    Map<String, Long> queryTypeStats();
}
