package org.dromara.app.co.service;

import org.dromara.app.co.domain.bo.CoRelatedPartyQualificationBo;
import org.dromara.app.co.domain.vo.CoRelatedPartyQualificationVo;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;

import java.util.Collection;
import java.util.List;

/**
 * 相关方资质证书 Service
 */
public interface ICoRelatedPartyQualificationService {

    CoRelatedPartyQualificationVo queryById(Long id);

    TableDataInfo<CoRelatedPartyQualificationVo> queryPageList(CoRelatedPartyQualificationBo bo, PageQuery pageQuery);

    List<CoRelatedPartyQualificationVo> queryList(CoRelatedPartyQualificationBo bo);

    Boolean insertByBo(CoRelatedPartyQualificationBo bo);

    Boolean updateByBo(CoRelatedPartyQualificationBo bo);

    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
