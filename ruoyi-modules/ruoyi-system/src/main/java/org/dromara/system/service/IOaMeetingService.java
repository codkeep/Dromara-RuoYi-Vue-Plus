package org.dromara.system.service;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.bo.OaMeetingBo;
import org.dromara.system.domain.vo.OaMeetingVo;

import java.util.List;

/**
 * 会议管理服务
 */
public interface IOaMeetingService {

    /**
     * 分页查询会议列表
     */
    TableDataInfo<OaMeetingVo> queryPageList(OaMeetingBo bo, PageQuery pageQuery);

    /**
     * 查询会议详情
     */
    OaMeetingVo queryById(Long id);

    /**
     * 新增会议
     */
    Long insertByBo(OaMeetingBo bo);

    /**
     * 修改会议
     */
    Boolean updateByBo(OaMeetingBo bo);

    /**
     * 删除会议
     */
    Boolean deleteWithValidByIds(List<Long> ids);

}
