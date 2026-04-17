package org.dromara.app.oa.service;

import org.dromara.app.oa.domain.vo.OaDocumentVo;
import org.dromara.app.oa.domain.bo.OaDocumentBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 公文主Service接口
 *
 * @author Lion Li
 * @date 2026-04-17
 */
public interface IOaDocumentService {

    /**
     * 查询公文主
     *
     * @param id 主键
     * @return 公文主
     */
    OaDocumentVo queryById(Long id);

    /**
     * 分页查询公文主列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 公文主分页列表
     */
    TableDataInfo<OaDocumentVo> queryPageList(OaDocumentBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的公文主列表
     *
     * @param bo 查询条件
     * @return 公文主列表
     */
    List<OaDocumentVo> queryList(OaDocumentBo bo);

    /**
     * 新增公文主
     *
     * @param bo 公文主
     * @return 是否新增成功
     */
    Boolean insertByBo(OaDocumentBo bo);

    /**
     * 修改公文主
     *
     * @param bo 公文主
     * @return 是否修改成功
     */
    Boolean updateByBo(OaDocumentBo bo);

    /**
     * 校验并批量删除公文主信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
