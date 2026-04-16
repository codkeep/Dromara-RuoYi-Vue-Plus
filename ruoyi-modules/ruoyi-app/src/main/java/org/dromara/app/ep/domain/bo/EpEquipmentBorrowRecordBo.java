package org.dromara.app.ep.domain.bo;

import org.dromara.app.ep.domain.EpEquipmentBorrowRecord;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * 资产借用归还记录业务对象 ep_equipment_borrow_record
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = EpEquipmentBorrowRecord.class, reverseConvertGenerate = false)
public class EpEquipmentBorrowRecordBo extends BaseEntity {

    /**
     * 主键ID
     */
    @NotNull(message = "主键ID不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 资产ID
     */
    @NotNull(message = "资产ID不能为空", groups = { AddGroup.class, EditGroup.class })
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
    @NotNull(message = "借用状态 1:借用中 2:已归还不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long borrowStatus;

    /**
     * 资产当前状态快照
     */
    private Long assetCurrentStatus;

    /**
     * 备注
     */
    private String remark;


}
