package org.dromara.system.domain.vo;

import lombok.Data;

/**
 * sys_file 上传返回对象
 */
@Data
public class SysFileUploadVo {

    /**
     * 文件主键ID
     */
    private String fileId;

    /**
     * 原始文件名
     */
    private String fileName;

    /**
     * 下载地址
     */
    private String url;
}

