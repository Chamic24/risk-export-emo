package com.chamic.riskexportdemo.model;


import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class TradingBehaviorExportRow {

    /** 规则类型：DAILY_LOTS / DAILY_ORDERS / HOURLY_ORDERS / LONG_HOLDING / ULTRA_FAST */
    @ExcelProperty("Rule")
    private String rule;

    /** 周期开始（Filter Criteria Start Date） */
    @ExcelProperty("Start Date")
    private String startDate;

    /** 周期结束（Filter Criteria End Date） */
    @ExcelProperty("End Date")
    private String endDate;

    /** 阈值（比如 Min Lots Threshold / Min Orders Threshold / Min Hours 等） */
    @ExcelProperty("Threshold")
    private String threshold;

    /** 客户名 */
    @ExcelProperty("Customer")
    private String customerName;

    /** 交易账号（MT5/MT4） */
    @ExcelProperty("Trading Account")
    private String tradingAccount;

    /** Backend Account（你列表里 Accounts 第二行那个 BKD-xxxxx） */
    @ExcelProperty("Backend Account")
    private String backendAccount;

    /** 组别（Group: Cent / Standard 等） */
    @ExcelProperty("Group")
    private String group;

    /** Agent */
    @ExcelProperty("Agent")
    private String agent;

    /** Commission Acc */
    @ExcelProperty("Commission Acc")
    private String commissionAcc;

    /** Sales */
    @ExcelProperty("Sales")
    private String sales;

    /** Sales Manager */
    @ExcelProperty("Sales Manager")
    private String salesManager;

    /** Country */
    @ExcelProperty("Country")
    private String country;

    /** Commission（列表里的 commission） */
    @ExcelProperty("Commission")
    private BigDecimal commission;

    /** P&L（列表里的 P&L） */
    @ExcelProperty("P&L")
    private BigDecimal profitLoss;

    /** 命中指标值（例如 Total Lots / Daily Orders / Hourly Orders / Holding Period / Ultra Fast ms） */
    @ExcelProperty("Metric Value")
    private String metricValue;

    /**
     * DAILY_LOTS 场景用：统计周期内的总手数（Lots）。
     * - 对应筛选项：Min Lots Threshold（最小手数阈值）
     * - 仅在 rule=DAILY_LOTS 时有意义，其它 rule 可为空
     */
    @ExcelProperty("Total Lots")
    private Double totalLots;

    /**
     * DAILY_ORDERS 场景用：统计周期内的总订单数（Orders）。
     * - 对应筛选项：Min Orders Threshold（最小订单数阈值）
     * - 仅在 rule=DAILY_ORDERS 时有意义，其它 rule 可为空
     */
    @ExcelProperty("Total Orders")
    private Integer totalOrders;

    /**
     * HOURLY_ORDERS 场景用：每小时订单数（Orders/Hour），用于判断“小时内下单频率过高”。
     * - 对应筛选项：Min Orders/Hour（最小每小时订单数阈值）
     * - 仅在 rule=HOURLY_ORDERS 时有意义，其它 rule 可为空
     */
    @ExcelProperty("Orders/Hour")
    private Integer ordersPerHour;

    /**
     * LONG_HOLDING 场景用：持仓天数（Holding Days）。
     * - 对应筛选项：Min Holding Days（最小持仓天数阈值）
     * - 仅在 rule=LONG_HOLDING 时有意义，其它 rule 可为空
     */
    @ExcelProperty("Holding Days")
    private Integer holdingDays;

    /**
     * ULTRA_FAST 场景用：执行耗时（秒），用于判断“超快/超频执行”。
     * - 对应筛选项：Max Execution Time (s)（最大允许执行时间，秒）
     * - 注意：这是 Max 阈值，筛选逻辑是 executionTimeSeconds <= maxExecutionTimeSeconds
     * - 仅在 rule=ULTRA_FAST 时有意义，其它 rule 可为空
     */
    @ExcelProperty("Execution Time (s)")
    private Integer executionTimeSeconds;


}

