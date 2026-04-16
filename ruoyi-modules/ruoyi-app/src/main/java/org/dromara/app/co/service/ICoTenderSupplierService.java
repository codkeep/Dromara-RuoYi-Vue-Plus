package org.dromara.app.co.service;

import org.dromara.app.co.domain.vo.CoTenderSupplierVo;
import org.dromara.app.co.domain.bo.CoTenderSupplierBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 招标供应商Service接口
 *
 * @author Lion Li
 * @date 2026-04-15
 */
public interface ICoTenderSupplierService {

    /**
     * 查询招标供应商
     *
     * @param id 主键
     * @return 招标供应商
     */
    CoTenderSupplierVo queryById(Long id);

    /**
     * 分页查询招标供应商列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 招标供应商分页列表
     */
    TableDataInfo<CoTenderSupplierVo> queryPageList(CoTenderSupplierBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的招标供应商列表
     *
     * @param bo 查询条件
     * @return 招标供应商列表
     */
    List<CoTenderSupplierVo> queryList(CoTenderSupplierBo bo);

    /**
     * 新增招标供应商
     *
     * @param bo 招标供应商
     * @return 是否新增成功
     */
    Boolean insertByBo(CoTenderSupplierBo bo);

    /**
     * 修改招标供应商
     *
     * @param bo 招标供应商
     * @return 是否修改成功
     */
    Boolean updateByBo(CoTenderSupplierBo bo);

    /**
     * 校验并批量删除招标供应商信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
