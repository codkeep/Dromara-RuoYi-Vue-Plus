package org.dromara.app.pj.service;

import org.dromara.app.pj.domain.vo.PjProjectCertificateVo;
import org.dromara.app.pj.domain.bo.PjProjectCertificateBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 用户角色定义Service接口
 *
 * @author Lion Li
 * @date 2026-04-15
 */
public interface IPjProjectCertificateService {

    /**
     * 查询用户角色定义
     *
     * @param id 主键
     * @return 用户角色定义
     */
    PjProjectCertificateVo queryById(Long id);

    /**
     * 分页查询用户角色定义列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 用户角色定义分页列表
     */
    TableDataInfo<PjProjectCertificateVo> queryPageList(PjProjectCertificateBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的用户角色定义列表
     *
     * @param bo 查询条件
     * @return 用户角色定义列表
     */
    List<PjProjectCertificateVo> queryList(PjProjectCertificateBo bo);

    /**
     * 新增用户角色定义
     *
     * @param bo 用户角色定义
     * @return 是否新增成功
     */
    Boolean insertByBo(PjProjectCertificateBo bo);

    /**
     * 修改用户角色定义
     *
     * @param bo 用户角色定义
     * @return 是否修改成功
     */
    Boolean updateByBo(PjProjectCertificateBo bo);

    /**
     * 校验并批量删除用户角色定义信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
