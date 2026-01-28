package com.chamic.riskexportdemo.model;


import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class LargeTransactionExportRow {

    /** 交易时间（字符串先跑通，后续可改 LocalDateTime） */
    @ExcelProperty("Time")
    private String time;

    /** 交易类型：Deposit / Withdrawal / Transfer 等 */
    @ExcelProperty("Type")
    private String type;

    /** 金额 */
    @ExcelProperty("Amount")
    private BigDecimal amount;

    /** 币种（USD / JPY / EUR ...） */
    @ExcelProperty("Currency")
    private String currency;

    /** 交易账号（MT4/MT5 Login） */
    @ExcelProperty("Trading Account")
    private String tradingAccount;

    /** 客户名 */
    @ExcelProperty("Customer Name")
    private String customerName;

    /** CRM 编号 / Backend Account（你系统内部账号） */
    @ExcelProperty("CRM Account")
    private String crmAccount;

    /** 代理名 */
    @ExcelProperty("Agent")
    private String agent;

    /** 佣金账号（返佣账号） */
    @ExcelProperty("Commission Acc")
    private String commissionAcc;

    /** Sales */
    @ExcelProperty("Sales")
    private String sales;

    /** Sales Manager */
    @ExcelProperty("Sales Manager")
    private String salesManager;

    /** 国家（客户国家/注册国家） */
    @ExcelProperty("Country")
    private String country;

    /** 支付渠道/方式（Bank / Card / Crypto 等，先写死跑通） */
    @ExcelProperty("Channel")
    private String channel;

    /** 备注/风险点（例如：短期大额入金/频繁出金等） */
    @ExcelProperty("Remark")
    private String remark;
}
