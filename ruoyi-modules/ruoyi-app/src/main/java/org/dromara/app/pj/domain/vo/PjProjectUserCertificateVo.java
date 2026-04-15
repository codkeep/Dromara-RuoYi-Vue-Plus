package org.dromara.app.pj.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.app.pj.domain.PjProjectUserCertificate;
import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;



/**
 * 人员证书视图对象 pj_project_user_certificate
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = PjProjectUserCertificate.class)
public class PjProjectUserCertificateVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @ExcelProperty(value = "主键ID")
    private Long id;

    /**
     * 项目用户ID
     */
    @ExcelProperty(value = "项目用户ID")
    private Long projectUserId;

    /**
     * 证书名称
     */
    @ExcelProperty(value = "证书名称")
    private String certificateName;

    /**
     * 证书类型字典项ID
     */
    @ExcelProperty(value = "证书类型字典项ID")
    private Long certificateTypeId;

    /**
     * 证书级别字典项ID
     */
    @ExcelProperty(value = "证书级别字典项ID")
    private Long certificateLevelId;

    /**
     * 证书编号
     */
    @ExcelProperty(value = "证书编号")
    private String certificateNo;

    /**
     * 发证机关
     */
    @ExcelProperty(value = "发证机关")
    private String issuingAuthority;

    /**
     * 证书有效期类型 1:有固定到期时间 2:长期有效
     */
    @ExcelProperty(value = "证书有效期类型 1:有固定到期时间 2:长期有效")
    private Long validityType;

    /**
     * 有效期开始时间
     */
    @ExcelProperty(value = "有效期开始时间")
    private Date validStartDate;

    /**
     * 有效期结束时间
     */
    @ExcelProperty(value = "有效期结束时间")
    private Date validEndDate;

    /**
     * 项目使用限制 1:可多项目使用 2:仅限单项目使用
     */
    @ExcelProperty(value = "项目使用限制 1:可多项目使用 2:仅限单项目使用")
    private Long projectUsageLimit;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    private String remark;


}
