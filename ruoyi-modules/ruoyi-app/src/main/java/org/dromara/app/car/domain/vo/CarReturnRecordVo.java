package org.dromara.app.car.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.app.car.domain.CarReturnRecord;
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
 * 还车登记视图对象 car_return_record
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = CarReturnRecord.class)
public class CarReturnRecordVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @ExcelProperty(value = "主键ID")
    private Long id;

    /**
     * 出车申请ID
     */
    @ExcelProperty(value = "出车申请ID")
    private Long applyId;

    /**
     * 申请编号
     */
    @ExcelProperty(value = "申请编号")
    private String applyNo;

    /**
     * 车辆ID
     */
    @ExcelProperty(value = "车辆ID")
    private Long vehicleId;

    private String plateNo;

    private String brandModel;

    private Long vehicleTypeId;

    /**
     * 驾驶员ID
     */
    @ExcelProperty(value = "驾驶员ID")
    private Long driverUserId;

    private String driverName;

    private String driverPhone;

    private String driverDeptName;

    /**
     * 实际还车时间
     */
    @ExcelProperty(value = "实际还车时间")
    private Date actualReturnTime;

    /**
     * 实际行驶里程
     */
    @ExcelProperty(value = "实际行驶里程")
    private Long actualMileage;

    /**
     * 过路费(元)
     */
    @ExcelProperty(value = "过路费(元)")
    private Long tollFee;

    /**
     * 停车费(元)
     */
    @ExcelProperty(value = "停车费(元)")
    private Long parkingFee;

    /**
     * 维修费用(元)
     */
    @ExcelProperty(value = "维修费用(元)")
    private Long maintenanceFee;

    /**
     * 洗车费用(元)
     */
    @ExcelProperty(value = "洗车费用(元)")
    private Long carWashFee;

    /**
     * 其他费用(元)
     */
    @ExcelProperty(value = "其他费用(元)")
    private Long otherFee;

    /**
     * 其他费用备注
     */
    @ExcelProperty(value = "其他费用备注")
    private String otherFeeRemark;

    /**
     * 总费用(元)
     */
    @ExcelProperty(value = "总费用(元)")
    private Long totalFee;

    /**
     * 车辆状况字典项ID
     */
    @ExcelProperty(value = "车辆状况字典项ID")
    private Long vehicleConditionId;

    /**
     * 还车人ID
     */
    @ExcelProperty(value = "还车人ID")
    private Long returnUserId;

    private String returnUserName;

    /**
     * 附件文件ID串
     */
    private String attachmentFileIds;

    /**
     * 损坏描述
     */
    @ExcelProperty(value = "损坏描述")
    private String damageDesc;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    private String remark;

    private Date createTime;


}
