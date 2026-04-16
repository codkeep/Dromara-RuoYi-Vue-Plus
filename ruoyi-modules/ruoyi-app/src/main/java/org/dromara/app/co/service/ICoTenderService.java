package org.dromara.app.co.service;

import org.dromara.app.co.domain.vo.CoTenderVo;
import org.dromara.app.co.domain.bo.CoTenderBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 招标主Service接口
 *
 * @author Lion Li
 * @date 2026-04-15
 */
public interface ICoTenderService {

    /**
     * 查询招标主
     *
     * @param id 主键
     * @return 招标主
     */
    CoTenderVo queryById(Long id);

    /**
     * 分页查询招标主列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 招标主分页列表
     */
    TableDataInfo<CoTenderVo> queryPageList(CoTenderBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的招标主列表
     *
     * @param bo 查询条件
     * @return 招标主列表
     */
    List<CoTenderVo> queryList(CoTenderBo bo);

    /**
     * 新增招标主
     *
     * @param bo 招标主
     * @return 是否新增成功
     */
    Boolean insertByBo(CoTenderBo bo);

    /**
     * 修改招标主
     *
     * @param bo 招标主
     * @return 是否修改成功
     */
    Boolean updateByBo(CoTenderBo bo);

    /**
     * 校验并批量删除招标主信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
