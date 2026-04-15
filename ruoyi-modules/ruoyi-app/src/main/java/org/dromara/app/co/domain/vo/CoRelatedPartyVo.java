package org.dromara.app.co.domain.vo;

import org.dromara.app.co.domain.CoRelatedParty;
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
 * 相关方信息视图对象 co_related_party
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = CoRelatedParty.class)
public class CoRelatedPartyVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @ExcelProperty(value = "主键ID")
    private Long id;

    /**
     * 企业名称
     */
    @ExcelProperty(value = "企业名称")
    private String companyName;

    /**
     * 企业代码
     */
    @ExcelProperty(value = "企业代码")
    private String companyCode;

    /**
     * 企业类型字典项ID
     */
    @ExcelProperty(value = "企业类型字典项ID")
    private Long companyTypeId;

    /**
     * 企业状态 1:正常 0:停用
     */
    @ExcelProperty(value = "企业状态 1:正常 0:停用")
    private Long companyStatus;

    /**
     * 联系人
     */
    @ExcelProperty(value = "联系人")
    private String contactPerson;

    /**
     * 联系电话
     */
    @ExcelProperty(value = "联系电话")
    private String contactPhone;

    /**
     * 电子邮箱
     */
    @ExcelProperty(value = "电子邮箱")
    private String email;

    /**
     * 注册地址
     */
    @ExcelProperty(value = "注册地址")
    private String registerAddress;

    /**
     * 业务范围
     */
    @ExcelProperty(value = "业务范围")
    private String businessScope;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    private String remark;


}
