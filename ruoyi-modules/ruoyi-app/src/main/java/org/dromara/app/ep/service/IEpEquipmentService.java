package org.dromara.app.ep.service;

import org.dromara.app.ep.domain.vo.EpEquipmentVo;
import org.dromara.app.ep.domain.bo.EpEquipmentBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 资产主Service接口
 *
 * @author Lion Li
 * @date 2026-04-15
 */
public interface IEpEquipmentService {

    /**
     * 查询资产主
     *
     * @param id 主键
     * @return 资产主
     */
    EpEquipmentVo queryById(Long id);

    /**
     * 分页查询资产主列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 资产主分页列表
     */
    TableDataInfo<EpEquipmentVo> queryPageList(EpEquipmentBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的资产主列表
     *
     * @param bo 查询条件
     * @return 资产主列表
     */
    List<EpEquipmentVo> queryList(EpEquipmentBo bo);

    /**
     * 新增资产主
     *
     * @param bo 资产主
     * @return 是否新增成功
     */
    Boolean insertByBo(EpEquipmentBo bo);

    /**
     * 修改资产主
     *
     * @param bo 资产主
     * @return 是否修改成功
     */
    Boolean updateByBo(EpEquipmentBo bo);

    /**
     * 校验并批量删除资产主信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
