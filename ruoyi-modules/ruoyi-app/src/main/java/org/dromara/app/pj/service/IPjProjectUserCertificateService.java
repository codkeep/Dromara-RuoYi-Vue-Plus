package org.dromara.app.pj.service;

import org.dromara.app.pj.domain.vo.PjProjectUserCertificateVo;
import org.dromara.app.pj.domain.bo.PjProjectUserCertificateBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 人员证书Service接口
 *
 * @author Lion Li
 * @date 2026-04-15
 */
public interface IPjProjectUserCertificateService {

    /**
     * 查询人员证书
     *
     * @param id 主键
     * @return 人员证书
     */
    PjProjectUserCertificateVo queryById(Long id);

    /**
     * 分页查询人员证书列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 人员证书分页列表
     */
    TableDataInfo<PjProjectUserCertificateVo> queryPageList(PjProjectUserCertificateBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的人员证书列表
     *
     * @param bo 查询条件
     * @return 人员证书列表
     */
    List<PjProjectUserCertificateVo> queryList(PjProjectUserCertificateBo bo);

    /**
     * 新增人员证书
     *
     * @param bo 人员证书
     * @return 是否新增成功
     */
    Boolean insertByBo(PjProjectUserCertificateBo bo);

    /**
     * 修改人员证书
     *
     * @param bo 人员证书
     * @return 是否修改成功
     */
    Boolean updateByBo(PjProjectUserCertificateBo bo);

    /**
     * 校验并批量删除人员证书信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
