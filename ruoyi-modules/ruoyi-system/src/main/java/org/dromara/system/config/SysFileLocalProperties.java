package org.dromara.system.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * sys_file 本地存储配置
 *
 * 可通过 application*.yml 覆盖 storagePath
 */
@Data
@Component
@ConfigurationProperties(prefix = "sys.file.local")
public class SysFileLocalProperties {

    /**
     * 本地文件存储根路径
     */
    private String storagePath = "./upload/sys-file";
}

