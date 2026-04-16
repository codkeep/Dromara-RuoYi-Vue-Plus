package org.dromara.app.oa.service;

import org.dromara.app.oa.domain.vo.OaMeetingVo;
import org.dromara.app.oa.domain.bo.OaMeetingBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 会议预约Service接口
 *
 * @author Lion Li
 * @date 2026-04-15
 */
public interface IOaMeetingService {

    /**
     * 查询会议预约
     *
     * @param id 主键
     * @return 会议预约
     */
    OaMeetingVo queryById(Long id);

    /**
     * 分页查询会议预约列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 会议预约分页列表
     */
    TableDataInfo<OaMeetingVo> queryPageList(OaMeetingBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的会议预约列表
     *
     * @param bo 查询条件
     * @return 会议预约列表
     */
    List<OaMeetingVo> queryList(OaMeetingBo bo);

    /**
     * 新增会议预约
     *
     * @param bo 会议预约
     * @return 是否新增成功
     */
    Boolean insertByBo(OaMeetingBo bo);

    /**
     * 修改会议预约
     *
     * @param bo 会议预约
     * @return 是否修改成功
     */
    Boolean updateByBo(OaMeetingBo bo);

    /**
     * 校验并批量删除会议预约信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
