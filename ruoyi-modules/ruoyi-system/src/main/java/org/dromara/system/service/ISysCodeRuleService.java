package org.dromara.system.service;

import org.dromara.system.domain.vo.SysCodeRuleVo;
import org.dromara.system.domain.bo.SysCodeRuleBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 编码规则主Service接口
 *
 * @author Lion Li
 * @date 2026-04-15
 */
public interface ISysCodeRuleService {

    /**
     * 查询编码规则主
     *
     * @param id 主键
     * @return 编码规则主
     */
    SysCodeRuleVo queryById(Long id);

    /**
     * 分页查询编码规则主列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 编码规则主分页列表
     */
    TableDataInfo<SysCodeRuleVo> queryPageList(SysCodeRuleBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的编码规则主列表
     *
     * @param bo 查询条件
     * @return 编码规则主列表
     */
    List<SysCodeRuleVo> queryList(SysCodeRuleBo bo);

    /**
     * 新增编码规则主
     *
     * @param bo 编码规则主
     * @return 是否新增成功
     */
    Boolean insertByBo(SysCodeRuleBo bo);

    /**
     * 修改编码规则主
     *
     * @param bo 编码规则主
     * @return 是否修改成功
     */
    Boolean updateByBo(SysCodeRuleBo bo);

    /**
     * 校验并批量删除编码规则主信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
