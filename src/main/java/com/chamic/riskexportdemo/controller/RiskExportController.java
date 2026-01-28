package com.chamic.riskexportdemo.controller;


import com.chamic.riskexportdemo.model.*;
import com.chamic.riskexportdemo.service.RiskService;
import com.chamic.riskexportdemo.util.ExcelExportUtil;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;

@RestController
public class RiskExportController {

    private final RiskService exportService;

    public RiskExportController(RiskService exportService) {
        this.exportService = exportService;
    }

    /** ip */
    @GetMapping("/api/risk/ip-analysis/export-xlsx")
    public void exportIpAnalysisXlsx(
            HttpServletResponse response,
            @RequestParam(name="searchIP", required=false) String searchIP,
            @RequestParam(name="searchCountry", required=false) String searchCountry,
            @RequestParam(name="sortBy", required=false) String sortBy,
            @RequestParam(name="sortOrder", required=false) String sortOrder
    ) throws IOException {

        List<IpAnalysisExportRow> rows = exportService.mockIpAnalysis(searchIP, searchCountry, sortBy, sortOrder);

        ExcelExportUtil.writeModel(
                response,
                "ip-analysis-" + LocalDate.now() + ".xlsx",
                "IP Analysis",
                IpAnalysisExportRow.class,
                rows
        );
    }


    /** country */
    @GetMapping("/api/risk/country-mismatch/export-xlsx")
    public void exportCountryMismatchXlsx(
            HttpServletResponse response,
            @RequestParam(name="search", required=false) String search,
            @RequestParam(name="sortBy", required=false) String sortBy,
            @RequestParam(name="sortOrder", required=false) String sortOrder
    ) throws IOException {

        List<CountryMismatchExportRow> list = exportService.mockCountryMismatch(search, sortBy, sortOrder);

        ExcelExportUtil.writeModel(
                response,
                "country-mismatch-" + LocalDate.now() + ".xlsx",
                "Country Mismatch",
                CountryMismatchExportRow.class,
                list
        );
    }


    /** device multi account（一个 device 对应多个账户明细，父/子行靠 rowType 区分） */
    @GetMapping("/api/risk/device-multi-account/export-xlsx")
    public void exportDeviceMultiAccountXlsx(
            HttpServletResponse response,
            @RequestParam(name = "searchDevice", required = false) String searchDevice
    ) throws IOException {

        List<DeviceMultiAccountExportRow> rows = exportService.mockDeviceMultiAccount(searchDevice);

        ExcelExportUtil.writeModel(
                response,
                "device-multi-account-" + LocalDate.now() + ".xlsx",
                "Device Multi-Account",
                DeviceMultiAccountExportRow.class,
                rows
        );
    }



    /** Customer Risk Classification */
    @GetMapping("/api/risk/customer-risk/export-xlsx")
    public void exportCustomerRiskXlsx(
            HttpServletResponse response,
            @RequestParam(name="riskLevel", required=false) String riskLevel,
            @RequestParam(name="startDate", required=false) String startDate,
            @RequestParam(name="endDate", required=false) String endDate,
            @RequestParam(name="search", required=false) String search,
            @RequestParam(name="sortBy", required=false) String sortBy,
            @RequestParam(name="sortOrder", required=false) String sortOrder
    ) throws IOException {

        List<CustomerRiskExportRow> rows =
                exportService.mockCustomerRisk(riskLevel, startDate, endDate, search, sortBy, sortOrder);

        ExcelExportUtil.writeModel(
                response,
                "customer-risk-" + LocalDate.now() + ".xlsx",
                "Customer Risk",
                CustomerRiskExportRow.class,
                rows
        );
    }



    /** Trading Behaviour Export*/
    @GetMapping("/api/risk/trading-behavior/export-xlsx")
    public void exportTradingBehaviorXlsx(
            HttpServletResponse response,
            @RequestParam(name="rule", required=false, defaultValue="DAILY_LOTS") String rule,
            @RequestParam(name="startDate", required=false) String startDate,
            @RequestParam(name="endDate", required=false) String endDate,

            @RequestParam(name="minLotsThreshold", required=false) Double minLotsThreshold,
            @RequestParam(name="minOrdersThreshold", required=false) Integer minOrdersThreshold,
            @RequestParam(name="minOrdersPerHour", required=false) Integer minOrdersPerHour,
            @RequestParam(name="minHoldingDays", required=false) Integer minHoldingDays,
            @RequestParam(name="maxExecutionTimeSeconds", required=false) Integer maxExecutionTimeSeconds,

            @RequestParam(name="search", required=false) String search,
            @RequestParam(name="sortBy", required=false) String sortBy,
            @RequestParam(name="sortOrder", required=false) String sortOrder
    ) throws IOException {

        List<TradingBehaviorExportRow> rows = exportService.mockTradingBehavior(
                rule, startDate, endDate,
                minLotsThreshold, minOrdersThreshold, minOrdersPerHour, minHoldingDays, maxExecutionTimeSeconds,
                search, sortBy, sortOrder
        );

        ExcelExportUtil.writeModel(
                response,
                "trading-behavior-" + rule + "-" + LocalDate.now() + ".xlsx",
                "Trading Behavior",
                TradingBehaviorExportRow.class,
                rows
        );
    }


    /** Trading Order Details*/

    @GetMapping("/api/risk/trading-behavior/order-details/export-xlsx")
    public void exportTradingOrderDetailsXlsx(
            HttpServletResponse response,
            @RequestParam(name="tradingAccount") String tradingAccount,
            @RequestParam(name="customerName") String customerName,
            @RequestParam(name="startDate") String startDate,
            @RequestParam(name="endDate") String endDate,
            @RequestParam(name="sortBy", required=false) String sortBy,
            @RequestParam(name="sortOrder", required=false) String sortOrder
    ) throws IOException {

        List<TradingOrderDetailExportRow> rows =
                exportService.mockTradingOrderDetails(tradingAccount, customerName, startDate, endDate, sortBy, sortOrder);

        ExcelExportUtil.writeModel(
                response,
                "order-details-" + tradingAccount + "-" + LocalDate.now() + ".xlsx",
                "Order Details",
                TradingOrderDetailExportRow.class,
                rows
        );
    }


}
