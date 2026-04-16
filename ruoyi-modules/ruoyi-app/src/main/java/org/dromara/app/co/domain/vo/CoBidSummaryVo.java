package org.dromara.app.co.domain.vo;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 投标管理统计视图对象
 */
@Data
public class CoBidSummaryVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 项目总数
     */
    private Long totalCount = 0L;

    /**
     * 活跃项目数
     */
    private Long activeCount = 0L;

    /**
     * 进行中项目数
     */
    private Long progressingCount = 0L;

    /**
     * 已中标项目数
     */
    private Long wonCount = 0L;

    /**
     * 中标金额合计（元）
     */
    private BigDecimal wonAmountTotal = BigDecimal.ZERO;
}
