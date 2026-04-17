package org.dromara.app.oa.service.impl;

import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.dromara.app.oa.domain.bo.OaDocumentReaderBo;
import org.dromara.app.oa.domain.vo.OaDocumentReaderVo;
import org.dromara.app.oa.domain.OaDocumentReader;
import org.dromara.app.oa.mapper.OaDocumentReaderMapper;
import org.dromara.app.oa.service.IOaDocumentReaderService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 公文可阅读人员Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-17
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class OaDocumentReaderServiceImpl implements IOaDocumentReaderService {

    private final OaDocumentReaderMapper baseMapper;

    /**
     * 查询公文可阅读人员
     *
     * @param id 主键
     * @return 公文可阅读人员
     */
    @Override
    public OaDocumentReaderVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询公文可阅读人员列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 公文可阅读人员分页列表
     */
    @Override
    public TableDataInfo<OaDocumentReaderVo> queryPageList(OaDocumentReaderBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<OaDocumentReader> lqw = buildQueryWrapper(bo);
        Page<OaDocumentReaderVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的公文可阅读人员列表
     *
     * @param bo 查询条件
     * @return 公文可阅读人员列表
     */
    @Override
    public List<OaDocumentReaderVo> queryList(OaDocumentReaderBo bo) {
        LambdaQueryWrapper<OaDocumentReader> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<OaDocumentReader> buildQueryWrapper(OaDocumentReaderBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<OaDocumentReader> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(OaDocumentReader::getId);
        lqw.eq(bo.getDocumentId() != null, OaDocumentReader::getDocumentId, bo.getDocumentId());
        lqw.eq(bo.getUserId() != null, OaDocumentReader::getUserId, bo.getUserId());
        lqw.eq(bo.getStatus() != null, OaDocumentReader::getStatus, bo.getStatus());
        return lqw;
    }

    /**
     * 新增公文可阅读人员
     *
     * @param bo 公文可阅读人员
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(OaDocumentReaderBo bo) {
        OaDocumentReader add = MapstructUtils.convert(bo, OaDocumentReader.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改公文可阅读人员
     *
     * @param bo 公文可阅读人员
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(OaDocumentReaderBo bo) {
        OaDocumentReader update = MapstructUtils.convert(bo, OaDocumentReader.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(OaDocumentReader entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除公文可阅读人员信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteByIds(ids) > 0;
    }
}
