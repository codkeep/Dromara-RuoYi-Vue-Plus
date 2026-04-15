package org.dromara.system.service.impl;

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
import org.dromara.system.domain.bo.SysFileCommentLikeBo;
import org.dromara.system.domain.vo.SysFileCommentLikeVo;
import org.dromara.system.domain.SysFileCommentLike;
import org.dromara.system.mapper.SysFileCommentLikeMapper;
import org.dromara.system.service.ISysFileCommentLikeService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 文件评论点赞Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class SysFileCommentLikeServiceImpl implements ISysFileCommentLikeService {

    private final SysFileCommentLikeMapper baseMapper;

    /**
     * 查询文件评论点赞
     *
     * @param id 主键
     * @return 文件评论点赞
     */
    @Override
    public SysFileCommentLikeVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询文件评论点赞列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 文件评论点赞分页列表
     */
    @Override
    public TableDataInfo<SysFileCommentLikeVo> queryPageList(SysFileCommentLikeBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<SysFileCommentLike> lqw = buildQueryWrapper(bo);
        Page<SysFileCommentLikeVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的文件评论点赞列表
     *
     * @param bo 查询条件
     * @return 文件评论点赞列表
     */
    @Override
    public List<SysFileCommentLikeVo> queryList(SysFileCommentLikeBo bo) {
        LambdaQueryWrapper<SysFileCommentLike> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<SysFileCommentLike> buildQueryWrapper(SysFileCommentLikeBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<SysFileCommentLike> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(SysFileCommentLike::getId);
        lqw.eq(bo.getUserId() != null, SysFileCommentLike::getUserId, bo.getUserId());
        lqw.eq(StringUtils.isNotBlank(bo.getCommentId()), SysFileCommentLike::getCommentId, bo.getCommentId());
        return lqw;
    }

    /**
     * 新增文件评论点赞
     *
     * @param bo 文件评论点赞
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(SysFileCommentLikeBo bo) {
        SysFileCommentLike add = MapstructUtils.convert(bo, SysFileCommentLike.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改文件评论点赞
     *
     * @param bo 文件评论点赞
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(SysFileCommentLikeBo bo) {
        SysFileCommentLike update = MapstructUtils.convert(bo, SysFileCommentLike.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(SysFileCommentLike entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除文件评论点赞信息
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
