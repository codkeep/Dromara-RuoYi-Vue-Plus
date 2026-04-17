package org.dromara.app.car.service;

import jakarta.servlet.http.HttpServletResponse;
import org.dromara.app.car.domain.vo.CarUseApplyVo;
import org.dromara.app.car.domain.bo.CarUseApplyBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 出车申请Service接口
 *
 * @author Lion Li
 * @date 2026-04-15
 */
public interface ICarUseApplyService {

    /**
     * 查询出车申请
     *
     * @param id 主键
     * @return 出车申请
     */
    CarUseApplyVo queryById(Long id);

    /**
     * 分页查询出车申请列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 出车申请分页列表
     */
    TableDataInfo<CarUseApplyVo> queryPageList(CarUseApplyBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的出车申请列表
     *
     * @param bo 查询条件
     * @return 出车申请列表
     */
    List<CarUseApplyVo> queryList(CarUseApplyBo bo);

    /**
     * 新增出车申请
     *
     * @param bo 出车申请
     * @return 是否新增成功
     */
    Boolean insertByBo(CarUseApplyBo bo);

    /**
     * 修改出车申请
     *
     * @param bo 出车申请
     * @return 是否修改成功
     */
    Boolean updateByBo(CarUseApplyBo bo);

    /**
     * 下载派车单
     *
     * @param id       主键
     * @param response 响应
     */
    void downloadDispatchSheet(Long id, HttpServletResponse response) throws Exception;

    /**
     * 校验并批量删除出车申请信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
