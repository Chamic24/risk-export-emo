package com.chamic.riskexportdemo.model;


import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * Customer Risk Classification 导出行
 * 对应页面表格：一行一个客户风险记录
 *
 * 字段来自 UI：
 * TYPE / CUSTOMER / REG DATE / DEPOSIT / LOTS / P&L / AGENT / SALES / COUNTRY / COMMISSION / RISK / ACTIONS
 */
@Data
public class CustomerRiskExportRow {

    /** 客户类型：例如 Potential High / Normal / High Risk 等（对应 TYPE） */
    @ExcelProperty("TYPE")
    private String type;

    /** 客户姓名（对应 CUSTOMER） */
    @ExcelProperty("CUSTOMER")
    private String customer;

    /** 注册日期（对应 REG DATE），建议格式：yyyy-MM-dd */
    @ExcelProperty("REG DATE")
    private String regDate;

    /** 入金/净入金金额（对应 DEPOSIT） */
    @ExcelProperty("DEPOSIT")
    private BigDecimal deposit;

    /** 手数（对应 LOTS） */
    @ExcelProperty("LOTS")
    private BigDecimal lots;

    /** 盈亏（对应 P&L） */
    @ExcelProperty("P&L")
    private BigDecimal profitLoss;

    /** Agent（对应 AGENT） */
    @ExcelProperty("AGENT")
    private String agent;

    /** Sales（对应 SALES） */
    @ExcelProperty("SALES")
    private String sales;

    /** 国家（对应 COUNTRY） */
    @ExcelProperty("COUNTRY")
    private String country;

    /** 佣金（对应 COMMISSION） */
    @ExcelProperty("COMMISSION")
    private BigDecimal commission;

    /** 风险分数（对应 RISK），0-100 之类 */
    @ExcelProperty("RISK")
    private Integer risk;

    /**
     * 动作/操作（对应 ACTIONS）
     * Excel 里一般用文本表示，例如 "Add Risk Record | Add to Whitelist"
     */
    @ExcelProperty("ACTIONS")
    private String actions;
}
