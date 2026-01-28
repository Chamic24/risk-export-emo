package com.chamic.riskexportdemo.model;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class IpCustomerExportRow {
    @ExcelProperty("Trading Account")
    private String tradingAccount;

    @ExcelProperty("Customer Name")
    private String customerName;

    @ExcelProperty("Backend Account")
    private String backendAccount;

    @ExcelProperty("Agent Name")
    private String agentName;

    @ExcelProperty("Commission Account")
    private String commissionAccount;

    @ExcelProperty("Sales Name")
    private String salesName;

    @ExcelProperty("Sales Manager")
    private String salesManager;

    @ExcelProperty("Country")
    private String country;

    @ExcelProperty("Profit/Loss")
    private BigDecimal profitLoss;

    // 可选：把“IP Address History”导出成一列（用 ; 拼接）
    @ExcelProperty("IP Address History")
    private String ipHistory;
}
