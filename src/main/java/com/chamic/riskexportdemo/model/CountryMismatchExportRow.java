package com.chamic.riskexportdemo.model;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.math.BigDecimal;

    @Data
    public class CountryMismatchExportRow {
        /** 客户名称（页面第一列） */
        @ExcelProperty("Customer Name")
        private String customerName;

        /** CRM 编号（页面第二列） */
        @ExcelProperty("CRM Number")
        private String crmNumber;

        /** 代理名称 */
        @ExcelProperty("Agent Name")
        private String agentName;

        /** 返佣账号/佣金账号 */
        @ExcelProperty("Commission Account")
        private String commissionAccount;

        /** 登录/访问的 IP 地址 */
        @ExcelProperty("IP Address")
        private String ipAddress;

        /** IP 解析国家 */
        @ExcelProperty("IP Country")
        private String ipCountry;

        /** 平台国家（例如平台注册/交易国家字段） */
        @ExcelProperty("Platform Country")
        private String platformCountry;

        /** CRM 国籍（CRM 上的 nationality 字段） */
        @ExcelProperty("CRM Nationality")
        private String crmNationality;

        /** 不一致类型（例如：IP≠Platform / IP≠CRM 等） */
        @ExcelProperty("Mismatch Type")
        private String mismatchType;

        /** 盈亏（Profit/Loss） */
        @ExcelProperty("Profit/Loss")
        private BigDecimal profitLoss;
    }

