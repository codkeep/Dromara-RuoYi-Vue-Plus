package org.dromara.app.ep.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.app.ep.domain.EpEquipmentBorrowRecord;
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
 * 资产借用归还记录视图对象 ep_equipment_borrow_record
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = EpEquipmentBorrowRecord.class)
public class EpEquipmentBorrowRecordVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @ExcelProperty(value = "主键ID")
    private Long id;

    /**
     * 资产ID
     */
    @ExcelProperty(value = "资产ID")
    private Long assetId;

    /**
     * 资产编号
     */
    private String assetCode;

    /**
     * 资产名称
     */
    private String assetName;

    /**
     * 借用人ID
     */
    @ExcelProperty(value = "借用人ID")
    private Long borrowUserId;

    /**
     * 借用人名称
     */
    private String borrowUserName;

    /**
     * 借用时间
     */
    @ExcelProperty(value = "借用时间")
    private Date borrowTime;

    /**
     * 借用事由
     */
    @ExcelProperty(value = "借用事由")
    private String borrowReason;

    /**
     * 预计归还日期
     */
    @ExcelProperty(value = "预计归还日期")
    private Date expectedReturnDate;

    /**
     * 实际归还时间
     */
    @ExcelProperty(value = "实际归还时间")
    private Date actualReturnTime;

    /**
     * 归还人ID
     */
    @ExcelProperty(value = "归还人ID")
    private Long returnUserId;

    /**
     * 归还人名称
     */
    private String returnUserName;

    /**
     * 归还状况 1:完好 2:轻微损坏 3:严重损坏
     */
    @ExcelProperty(value = "归还状况 1:完好 2:轻微损坏 3:严重损坏")
    private Long returnCondition;

    /**
     * 归还说明
     */
    @ExcelProperty(value = "归还说明")
    private String returnDesc;

    /**
     * 借用状态 1:借用中 2:已归还
     */
    @ExcelProperty(value = "借用状态 1:借用中 2:已归还")
    private Long borrowStatus;

    /**
     * 资产当前状态快照
     */
    @ExcelProperty(value = "资产当前状态快照")
    private Long assetCurrentStatus;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    private String remark;


}
