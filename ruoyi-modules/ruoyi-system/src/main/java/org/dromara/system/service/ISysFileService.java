package org.dromara.system.service;

import org.dromara.system.domain.vo.SysFileVo;
import org.dromara.system.domain.bo.SysFileBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 文件Service接口
 *
 * @author Lion Li
 * @date 2026-04-15
 */
public interface ISysFileService {

    /**
     * 查询文件
     *
     * @param id 主键
     * @return 文件
     */
    SysFileVo queryById(Long id);

    /**
     * 分页查询文件列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 文件分页列表
     */
    TableDataInfo<SysFileVo> queryPageList(SysFileBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的文件列表
     *
     * @param bo 查询条件
     * @return 文件列表
     */
    List<SysFileVo> queryList(SysFileBo bo);

    /**
     * 新增文件
     *
     * @param bo 文件
     * @return 是否新增成功
     */
    Boolean insertByBo(SysFileBo bo);

    /**
     * 修改文件
     *
     * @param bo 文件
     * @return 是否修改成功
     */
    Boolean updateByBo(SysFileBo bo);

    /**
     * 校验并批量删除文件信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
