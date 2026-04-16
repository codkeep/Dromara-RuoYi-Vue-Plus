package org.dromara.system.service;

import org.dromara.system.domain.vo.SysFileVo;
import org.dromara.system.domain.bo.SysFileBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.springframework.web.multipart.MultipartFile;

import jakarta.servlet.http.HttpServletResponse;

import java.util.Collection;
import java.util.List;
import java.io.IOException;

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
     * 根据主键集合查询文件列表
     *
     * @param ids 主键集合
     * @return 文件列表
     */
    List<SysFileVo> listByIds(Collection<Long> ids);

    /**
     * 上传本地文件并写入 sys_file
     *
     * @param file 文件
     * @param bo   附带业务字段
     * @return 文件信息
     */
    SysFileVo upload(MultipartFile file, SysFileBo bo);

    /**
     * 根据主键下载文件
     *
     * @param id       文件ID
     * @param response 响应
     */
    void download(Long id, HttpServletResponse response) throws IOException;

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
