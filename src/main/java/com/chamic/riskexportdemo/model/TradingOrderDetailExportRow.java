package com.chamic.riskexportdemo.model;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class TradingOrderDetailExportRow {

    /** 客户名（为了Excel可读性，每行都重复） */
    @ExcelProperty("Customer")
    private String customerName;

    /** Trading Account（为了Excel可读性，每行都重复） */
    @ExcelProperty("Trading Account")
    private String tradingAccount;

    /** Period Start（为了Excel可读性） */
    @ExcelProperty("Start Date")
    private String startDate;

    /** Period End（为了Excel可读性） */
    @ExcelProperty("End Date")
    private String endDate;

    /** Order ID */
    @ExcelProperty("Order ID")
    private String orderId;

    /** Symbol */
    @ExcelProperty("Symbol")
    private String symbol;

    /** Type：Buy/Sell */
    @ExcelProperty("Type")
    private String type;

    /** Lots */
    @ExcelProperty("Lots")
    private BigDecimal lots;

    /** Open Price */
    @ExcelProperty("Open Price")
    private BigDecimal openPrice;

    /** Close Price */
    @ExcelProperty("Close Price")
    private BigDecimal closePrice;

    /** Open Time */
    @ExcelProperty("Open Time")
    private String openTime;

    /** Close Time */
    @ExcelProperty("Close Time")
    private String closeTime;

    /** Duration（例如 5d 9h 12m） */
    @ExcelProperty("Duration")
    private String duration;

    /** P&L */
    @ExcelProperty("P&L")
    private BigDecimal profitLoss;

    /** Commission */
    @ExcelProperty("Commission")
    private BigDecimal commission;
}
