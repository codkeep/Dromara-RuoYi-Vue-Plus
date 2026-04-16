package org.dromara.app.co.domain.vo;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 合同统计视图对象
 *
 * @author Cursor
 * @date 2026-04-16
 */
@Data
public class CoContractStatsVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 合同数量
     */
    private Long totalCount;

    /**
     * 合同总额
     */
    private BigDecimal contractAmountTotal;

    /**
     * 待收款总额
     */
    private BigDecimal receivableAmountTotal;

    /**
     * 待付款总额
     */
    private BigDecimal payableAmountTotal;

    /**
     * 质保金总额
     */
    private BigDecimal bondAmountTotal;
}
