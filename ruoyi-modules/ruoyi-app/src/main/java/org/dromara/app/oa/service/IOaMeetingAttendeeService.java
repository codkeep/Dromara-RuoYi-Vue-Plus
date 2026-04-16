package org.dromara.app.oa.service;

import org.dromara.app.oa.domain.vo.OaMeetingAttendeeVo;
import org.dromara.app.oa.domain.bo.OaMeetingAttendeeBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 会议参会人员Service接口
 *
 * @author Lion Li
 * @date 2026-04-15
 */
public interface IOaMeetingAttendeeService {

    /**
     * 查询会议参会人员
     *
     * @param id 主键
     * @return 会议参会人员
     */
    OaMeetingAttendeeVo queryById(Long id);

    /**
     * 分页查询会议参会人员列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 会议参会人员分页列表
     */
    TableDataInfo<OaMeetingAttendeeVo> queryPageList(OaMeetingAttendeeBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的会议参会人员列表
     *
     * @param bo 查询条件
     * @return 会议参会人员列表
     */
    List<OaMeetingAttendeeVo> queryList(OaMeetingAttendeeBo bo);

    /**
     * 新增会议参会人员
     *
     * @param bo 会议参会人员
     * @return 是否新增成功
     */
    Boolean insertByBo(OaMeetingAttendeeBo bo);

    /**
     * 修改会议参会人员
     *
     * @param bo 会议参会人员
     * @return 是否修改成功
     */
    Boolean updateByBo(OaMeetingAttendeeBo bo);

    /**
     * 校验并批量删除会议参会人员信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
