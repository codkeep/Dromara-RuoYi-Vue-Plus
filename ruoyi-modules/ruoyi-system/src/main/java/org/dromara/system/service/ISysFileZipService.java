package org.dromara.system.service;

import org.dromara.system.domain.vo.SysFileZipVo;
import org.dromara.system.domain.bo.SysFileZipBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 打包历史Service接口
 *
 * @author Lion Li
 * @date 2026-04-15
 */
public interface ISysFileZipService {

    /**
     * 查询打包历史
     *
     * @param id 主键
     * @return 打包历史
     */
    SysFileZipVo queryById(Long id);

    /**
     * 分页查询打包历史列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 打包历史分页列表
     */
    TableDataInfo<SysFileZipVo> queryPageList(SysFileZipBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的打包历史列表
     *
     * @param bo 查询条件
     * @return 打包历史列表
     */
    List<SysFileZipVo> queryList(SysFileZipBo bo);

    /**
     * 新增打包历史
     *
     * @param bo 打包历史
     * @return 是否新增成功
     */
    Boolean insertByBo(SysFileZipBo bo);

    /**
     * 修改打包历史
     *
     * @param bo 打包历史
     * @return 是否修改成功
     */
    Boolean updateByBo(SysFileZipBo bo);

    /**
     * 校验并批量删除打包历史信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
