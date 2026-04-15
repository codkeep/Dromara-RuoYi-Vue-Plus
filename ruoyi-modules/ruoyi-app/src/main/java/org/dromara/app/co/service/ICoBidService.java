package org.dromara.app.co.service;

import org.dromara.app.co.domain.vo.CoBidVo;
import org.dromara.app.co.domain.vo.CoBidSummaryVo;
import org.dromara.app.co.domain.bo.CoBidBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 投标主Service接口
 *
 * @author Lion Li
 * @date 2026-04-15
 */
public interface ICoBidService {

    /**
     * 查询投标主
     *
     * @param id 主键
     * @return 投标主
     */
    CoBidVo queryById(Long id);

    /**
     * 分页查询投标主列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 投标主分页列表
     */
    TableDataInfo<CoBidVo> queryPageList(CoBidBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的投标主列表
     *
     * @param bo 查询条件
     * @return 投标主列表
     */
    List<CoBidVo> queryList(CoBidBo bo);

    /**
     * 查询投标管理统计
     *
     * @param bo 查询条件
     * @return 统计结果
     */
    CoBidSummaryVo querySummary(CoBidBo bo);

    /**
     * 新增投标主
     *
     * @param bo 投标主
     * @return 是否新增成功
     */
    Boolean insertByBo(CoBidBo bo);

    /**
     * 修改投标主
     *
     * @param bo 投标主
     * @return 是否修改成功
     */
    Boolean updateByBo(CoBidBo bo);

    /**
     * 校验并批量删除投标主信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
