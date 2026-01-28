package com.chamic.riskexportdemo.model;


import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * Device Multi-Account 导出行（一个 model 同时支持父/子两类行）
 *
 * RowType:
 * - DEVICE：父级汇总行（Device ID / Accounts / Countries / Last Seen）
 * - ACCOUNT：子级明细行（Trading Account / Customer Name / CRM Account / Agent / Commission Acc / Sales / Sales Manager / Country / P&L）
 */
@Data
public class DeviceMultiAccountExportRow {

    /** 行类型：DEVICE=汇总行，ACCOUNT=明细行（可保留，方便肉眼区分） */
    @ExcelProperty("Row Type")
    private String rowType;

    // ===== 父级字段（顶部表格） =====

    /** Device ID（父行必填，子行可重复填，方便看归属） */
    @ExcelProperty("Device ID")
    private String deviceId;

    /** Accounts（父行必填：该 device 下账户数量） */
    @ExcelProperty("Accounts")
    private Integer accounts;

    /** Countries（父行必填：多个国家用 ; 拼接，如 "United States;Canada"） */
    @ExcelProperty("Countries")
    private String countries;

    /** Last Seen（父行必填：最后出现日期/时间） */
    @ExcelProperty("Last Seen")
    private String lastSeen;

    // ===== 子级字段（Account Details 表格） =====

    /** Trading Account（子行必填） */
    @ExcelProperty("Trading Account")
    private String tradingAccount;

    /** Customer Name（子行必填） */
    @ExcelProperty("Customer Name")
    private String customerName;

    /** CRM Account（子行必填） */
    @ExcelProperty("CRM Account")
    private String crmAccount;

    /** Agent（子行必填） */
    @ExcelProperty("Agent")
    private String agent;

    /** Commission Acc（子行必填） */
    @ExcelProperty("Commission Acc")
    private String commissionAcc;

    /** Sales（子行必填） */
    @ExcelProperty("Sales")
    private String sales;

    /** Sales Manager（子行必填） */
    @ExcelProperty("Sales Manager")
    private String salesManager;

    /** Country（子行必填：客户国家） */
    @ExcelProperty("Country")
    private String country;

    /** P&L（子行必填） */
    @ExcelProperty("P&L")
    private BigDecimal pnl;
}
