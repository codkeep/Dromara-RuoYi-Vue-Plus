package org.dromara.app.ep.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 资产借用归还记录对象 ep_equipment_borrow_record
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("ep_equipment_borrow_record")
public class EpEquipmentBorrowRecord extends TenantEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 资产ID
     */
    private Long assetId;

    /**
     * 借用人ID
     */
    private Long borrowUserId;

    /**
     * 借用时间
     */
    private Date borrowTime;

    /**
     * 借用事由
     */
    private String borrowReason;

    /**
     * 预计归还日期
     */
    private Date expectedReturnDate;

    /**
     * 实际归还时间
     */
    private Date actualReturnTime;

    /**
     * 归还人ID
     */
    private Long returnUserId;

    /**
     * 归还状况 1:完好 2:轻微损坏 3:严重损坏
     */
    private Long returnCondition;

    /**
     * 归还说明
     */
    private String returnDesc;

    /**
     * 借用状态 1:借用中 2:已归还
     */
    private Long borrowStatus;

    /**
     * 资产当前状态快照
     */
    private Long assetCurrentStatus;

    /**
     * 备注
     */
    private String remark;

    /**
     * 版本号
     */
    @Version
    private Long version;

    /**
     * 删除标志（0代表存在 1代表删除）
     */
    @TableLogic
    private String delFlag;


}
