package org.dromara.system.service;

import org.dromara.system.domain.vo.SysFileCommentLikeVo;
import org.dromara.system.domain.bo.SysFileCommentLikeBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 文件评论点赞Service接口
 *
 * @author Lion Li
 * @date 2026-04-15
 */
public interface ISysFileCommentLikeService {

    /**
     * 查询文件评论点赞
     *
     * @param id 主键
     * @return 文件评论点赞
     */
    SysFileCommentLikeVo queryById(Long id);

    /**
     * 分页查询文件评论点赞列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 文件评论点赞分页列表
     */
    TableDataInfo<SysFileCommentLikeVo> queryPageList(SysFileCommentLikeBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的文件评论点赞列表
     *
     * @param bo 查询条件
     * @return 文件评论点赞列表
     */
    List<SysFileCommentLikeVo> queryList(SysFileCommentLikeBo bo);

    /**
     * 新增文件评论点赞
     *
     * @param bo 文件评论点赞
     * @return 是否新增成功
     */
    Boolean insertByBo(SysFileCommentLikeBo bo);

    /**
     * 修改文件评论点赞
     *
     * @param bo 文件评论点赞
     * @return 是否修改成功
     */
    Boolean updateByBo(SysFileCommentLikeBo bo);

    /**
     * 校验并批量删除文件评论点赞信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
