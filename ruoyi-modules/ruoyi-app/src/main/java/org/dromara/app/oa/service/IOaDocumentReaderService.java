package org.dromara.app.oa.service;

import org.dromara.app.oa.domain.vo.OaDocumentReaderVo;
import org.dromara.app.oa.domain.bo.OaDocumentReaderBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 公文可阅读人员Service接口
 *
 * @author Lion Li
 * @date 2026-04-17
 */
public interface IOaDocumentReaderService {

    /**
     * 查询公文可阅读人员
     *
     * @param id 主键
     * @return 公文可阅读人员
     */
    OaDocumentReaderVo queryById(Long id);

    /**
     * 分页查询公文可阅读人员列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 公文可阅读人员分页列表
     */
    TableDataInfo<OaDocumentReaderVo> queryPageList(OaDocumentReaderBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的公文可阅读人员列表
     *
     * @param bo 查询条件
     * @return 公文可阅读人员列表
     */
    List<OaDocumentReaderVo> queryList(OaDocumentReaderBo bo);

    /**
     * 新增公文可阅读人员
     *
     * @param bo 公文可阅读人员
     * @return 是否新增成功
     */
    Boolean insertByBo(OaDocumentReaderBo bo);

    /**
     * 修改公文可阅读人员
     *
     * @param bo 公文可阅读人员
     * @return 是否修改成功
     */
    Boolean updateByBo(OaDocumentReaderBo bo);

    /**
     * 校验并批量删除公文可阅读人员信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
