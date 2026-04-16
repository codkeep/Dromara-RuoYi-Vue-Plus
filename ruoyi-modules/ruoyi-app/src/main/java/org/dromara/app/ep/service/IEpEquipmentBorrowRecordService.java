package org.dromara.app.ep.service;

import org.dromara.app.ep.domain.vo.EpEquipmentBorrowRecordVo;
import org.dromara.app.ep.domain.bo.EpEquipmentBorrowRecordBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 资产借用归还记录Service接口
 *
 * @author Lion Li
 * @date 2026-04-15
 */
public interface IEpEquipmentBorrowRecordService {

    /**
     * 查询资产借用归还记录
     *
     * @param id 主键
     * @return 资产借用归还记录
     */
    EpEquipmentBorrowRecordVo queryById(Long id);

    /**
     * 分页查询资产借用归还记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 资产借用归还记录分页列表
     */
    TableDataInfo<EpEquipmentBorrowRecordVo> queryPageList(EpEquipmentBorrowRecordBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的资产借用归还记录列表
     *
     * @param bo 查询条件
     * @return 资产借用归还记录列表
     */
    List<EpEquipmentBorrowRecordVo> queryList(EpEquipmentBorrowRecordBo bo);

    /**
     * 新增资产借用归还记录
     *
     * @param bo 资产借用归还记录
     * @return 是否新增成功
     */
    Boolean insertByBo(EpEquipmentBorrowRecordBo bo);

    /**
     * 修改资产借用归还记录
     *
     * @param bo 资产借用归还记录
     * @return 是否修改成功
     */
    Boolean updateByBo(EpEquipmentBorrowRecordBo bo);

    /**
     * 校验并批量删除资产借用归还记录信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
