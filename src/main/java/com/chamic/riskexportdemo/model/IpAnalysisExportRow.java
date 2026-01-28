package com.chamic.riskexportdemo.model;


import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class IpAnalysisExportRow {

    /** 行类型：用于区分父级/子级行。IP=汇总行（一个IP一行），CUSTOMER=明细行（同一IP下的客户列表） */
    @ExcelProperty("Row Type")
    private String rowType;

    // =========================
    // 父级（IP 汇总行）字段
    // =========================

    /** IP 地址（父级行：该IP；子级行：所属父级IP，便于在Excel里“挂载”到同一个IP下面） */
    @ExcelProperty("IP Address")
    private String ipAddress;

    /** IP 解析国家/地区（父级行使用；子级行一般可留空或重复父级） */
    @ExcelProperty("Country")
    private String ipCountry;

    /** 该 IP 对应的客户数量（父级行使用，建议与该IP下明细行数量一致） */
    @ExcelProperty("Customer Count")
    private Integer customerCount;

    // =========================
    // 子级（Customer 明细行）字段
    // =========================

    /** 交易账号（例如 MT4/MT5 登录号） */
    @ExcelProperty("Trading Account")
    private String tradingAccount;

    /** 客户名称 */
    @ExcelProperty("Customer Name")
    private String customerName;

    /** 后台账号/CRM内部账号（你系统里的 backend account / customer id） */
    @ExcelProperty("Backend Account")
    private String backendAccount;

    /** 代理名称（Agent） */
    @ExcelProperty("Agent")
    private String agent;

    /** 佣金账号/返佣账号（Commission Account） */
    @ExcelProperty("Commission Acc")
    private String commissionAcc;

    /** 销售姓名（Sales） */
    @ExcelProperty("Sales")
    private String sales;

    /** 销售经理（Sales Manager） */
    @ExcelProperty("Sales Manager")
    private String salesManager;

    /** 客户国家/地区（与IP国家区分开：客户注册国家/居住国家等） */
    @ExcelProperty("Customer Country")
    private String customerCountry;

    /** 佣金金额（如页面有 Commission 列就填；没有可不填或删掉字段） */
    @ExcelProperty("Commission")
    private BigDecimal commission;

    /** 盈亏（Profit/Loss） */
    @ExcelProperty("Profit/Loss")
    private BigDecimal profitLoss;

    /** IP 历史（同一客户的历史IP列表；建议用 ; 连接，便于在一个单元格展示） */
    @ExcelProperty("IP Address History")
    private String ipHistory;
}
