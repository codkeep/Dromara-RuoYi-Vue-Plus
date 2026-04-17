package org.dromara.app.car.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.app.car.domain.CarVehicle;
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
 * 车辆主视图对象 car_vehicle
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = CarVehicle.class)
public class CarVehicleVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @ExcelProperty(value = "主键ID")
    private Long id;

    /**
     * 车牌号
     */
    @ExcelProperty(value = "车牌号")
    private String plateNo;

    /**
     * 品牌型号
     */
    @ExcelProperty(value = "品牌型号")
    private String brandModel;

    /**
     * 车辆类型字典项ID
     */
    @ExcelProperty(value = "车辆类型字典项ID")
    private Long vehicleTypeId;

    /**
     * 燃料类型字典项ID
     */
    @ExcelProperty(value = "燃料类型字典项ID")
    private Long fuelTypeId;

    /**
     * 购买日期
     */
    @ExcelProperty(value = "购买日期")
    private Date purchaseDate;

    /**
     * 座位数
     */
    @ExcelProperty(value = "座位数")
    private Long seatCount;

    /**
     * 发动机号
     */
    @ExcelProperty(value = "发动机号")
    private String engineNo;

    /**
     * 车架号
     */
    @ExcelProperty(value = "车架号")
    private String frameNo;

    /**
     * 使用部门ID
     */
    @ExcelProperty(value = "使用部门ID")
    private Long useDeptId;

    /**
     * 使用部门名称
     */
    private String useDeptName;

    /**
     * 当前里程
     */
    @ExcelProperty(value = "当前里程")
    private Long currentMileage;

    /**
     * 保险公司
     */
    @ExcelProperty(value = "保险公司")
    private String insuranceCompany;

    /**
     * 保险单号
     */
    @ExcelProperty(value = "保险单号")
    private String insurancePolicyNo;

    /**
     * 保险到期日期
     */
    @ExcelProperty(value = "保险到期日期")
    private Date insuranceExpireDate;

    /**
     * 年检日期
     */
    @ExcelProperty(value = "年检日期")
    private Date annualInspectionDate;

    /**
     * 下次年检日期
     */
    @ExcelProperty(value = "下次年检日期")
    private Date nextAnnualInspectionDate;

    /**
     * 车辆状态 1:正常 2:使用中 3:维修中 4:停用
     */
    @ExcelProperty(value = "车辆状态 1:正常 2:使用中 3:维修中 4:停用")
    private Long vehicleStatus;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    private String remark;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新时间
     */
    private Date updateTime;


}
