package org.dromara.app.car.service;

import jakarta.servlet.http.HttpServletResponse;
import org.dromara.app.car.domain.vo.CarReturnRecordVo;
import org.dromara.app.car.domain.bo.CarReturnRecordBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 还车登记Service接口
 *
 * @author Lion Li
 * @date 2026-04-15
 */
public interface ICarReturnRecordService {

    /**
     * 查询还车登记
     *
     * @param id 主键
     * @return 还车登记
     */
    CarReturnRecordVo queryById(Long id);

    /**
     * 分页查询还车登记列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 还车登记分页列表
     */
    TableDataInfo<CarReturnRecordVo> queryPageList(CarReturnRecordBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的还车登记列表
     *
     * @param bo 查询条件
     * @return 还车登记列表
     */
    List<CarReturnRecordVo> queryList(CarReturnRecordBo bo);

    /**
     * 新增还车登记
     *
     * @param bo 还车登记
     * @return 是否新增成功
     */
    Boolean insertByBo(CarReturnRecordBo bo);

    /**
     * 修改还车登记
     *
     * @param bo 还车登记
     * @return 是否修改成功
     */
    Boolean updateByBo(CarReturnRecordBo bo);

    /**
     * 打印还车记录
     *
     * @param id       主键
     * @param response 响应
     */
    void downloadPrintFile(Long id, HttpServletResponse response) throws Exception;

    /**
     * 校验并批量删除还车登记信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
