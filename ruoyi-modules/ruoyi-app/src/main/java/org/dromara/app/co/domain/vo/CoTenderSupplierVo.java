package org.dromara.app.co.domain.vo;

import org.dromara.app.co.domain.CoTenderSupplier;
import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;



/**
 * 招标供应商视图对象 co_tender_supplier
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = CoTenderSupplier.class)
public class CoTenderSupplierVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @ExcelProperty(value = "主键ID")
    private Long id;

    /**
     * 招标ID
     */
    @ExcelProperty(value = "招标ID")
    private Long tenderId;

    /**
     * 供应商名称
     */
    @ExcelProperty(value = "供应商名称")
    private String supplierName;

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
     * 公司地址
     */
    @ExcelProperty(value = "公司地址")
    private String companyAddress;

    /**
     * 报价情况
     */
    @ExcelProperty(value = "报价情况")
    private String quoteInfo;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    private String remark;

    /**
     * 是否为中标供应商（页面辅助字段）
     */
    private Boolean winningSupplier;

    /**
     * 资质文件（页面辅助字段）
     */
    private List<String> qualificationFiles;

    /**
     * 资质文件ID（页面辅助字段）
     */
    private List<String> qualificationFileIds;

    /**
     * 投标文件（页面辅助字段）
     */
    private List<String> bidFiles;

    /**
     * 投标文件ID（页面辅助字段）
     */
    private List<String> bidFileIds;


}
