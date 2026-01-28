package com.chamic.riskexportdemo.service;

import com.chamic.riskexportdemo.model.*;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;


@Service
public class RiskService {
    /** ip */
    public List<IpAnalysisExportRow> mockIpAnalysis(String searchIP,
                                                    String searchCountry,
                                                    String sortBy,
                                                    String sortOrder) {
        List<IpAnalysisExportRow> list = new ArrayList<>();

        // 父级：每个 IP 统计“多个客户”
        list.add(ipRow("192.168.1.100", "Japan", 2));
        list.add(ipRow("8.8.8.8", "China", 2));

        // 筛选只作用在父级 IP 行
        if (searchIP != null && !searchIP.isBlank()) {
            list.removeIf(r -> "IP".equals(r.getRowType())
                    && (r.getIpAddress() == null || !r.getIpAddress().contains(searchIP)));
        }
        if (searchCountry != null && !searchCountry.isBlank()) {
            String s = searchCountry.toLowerCase();
            list.removeIf(r -> "IP".equals(r.getRowType())
                    && (r.getIpCountry() == null || !r.getIpCountry().toLowerCase().contains(s)));
        }

        // 子级：每个 IP 固定追加 X 个客户
        List<IpAnalysisExportRow> ipRows = list.stream().filter(r -> "IP".equals(r.getRowType())).toList();
        for (IpAnalysisExportRow ip : ipRows) {
            String ipAddr = ip.getIpAddress();

            if ("192.168.1.100".equals(ipAddr)) {
                list.add(customerRow(ipAddr, "MT5-200000", "Zhang Wei", "BKD-300000",
                        "Agent Smith", "COM-400000", "Sales Anna", "Manager Zhang",
                        "Japan", new BigDecimal("285.14"), new BigDecimal("15000.00"),
                        "192.168.1.100;192.168.1.101;192.168.1.102"));

                list.add(customerRow(ipAddr, "MT5-200001", "Sarah Kim", "BKD-300001",
                        "Agent Chen", "COM-400001", "Sales Anna", "Manager Williams",
                        "Japan", new BigDecimal("422.33"), new BigDecimal("-3240.00"),
                        "192.168.1.100;8.8.8.8"));
            } else if ("8.8.8.8".equals(ipAddr)) {
                list.add(customerRow(ipAddr, "MT5-300000", "Emma Davis", "BKD-400000",
                        "Agent A", "COM-500000", "Sales 1", "Manager X",
                        "China", new BigDecimal("160.85"), new BigDecimal("8975.00"),
                        "8.8.8.8;192.168.1.100"));

                list.add(customerRow(ipAddr, "MT5-300001", "James Taylor", "BKD-400001",
                        "Agent B", "COM-500001", "Sales 2", "Manager Y",
                        "China", new BigDecimal("325.63"), new BigDecimal("-1250.00"),
                        "8.8.8.8;1.1.1.1"));
            }
        }

        return list;
    }

    private IpAnalysisExportRow ipRow(String ipAddress, String ipCountry, Integer customerCount) {
        IpAnalysisExportRow r = new IpAnalysisExportRow();
        r.setRowType("IP");
        r.setIpAddress(ipAddress);
        r.setIpCountry(ipCountry);
        r.setCustomerCount(customerCount);
        return r;
    }

    private IpAnalysisExportRow customerRow(String ipAddress,
                                            String tradingAccount,
                                            String customerName,
                                            String backendAccount,
                                            String agent,
                                            String commissionAcc,
                                            String sales,
                                            String salesManager,
                                            String customerCountry,
                                            BigDecimal commission,
                                            BigDecimal profitLoss,
                                            String ipHistory) {
        IpAnalysisExportRow r = new IpAnalysisExportRow();
        r.setRowType("CUSTOMER");
        r.setIpAddress(ipAddress);
        r.setTradingAccount(tradingAccount);
        r.setCustomerName(customerName);
        r.setBackendAccount(backendAccount);
        r.setAgent(agent);
        r.setCommissionAcc(commissionAcc);
        r.setSales(sales);
        r.setSalesManager(salesManager);
        r.setCustomerCountry(customerCountry);
        r.setCommission(commission);
        r.setProfitLoss(profitLoss);
        r.setIpHistory(ipHistory);
        return r;
    }

    /** country */
    public List<CountryMismatchExportRow> mockCountryMismatch(String search, String sortBy, String sortOrder) {
        List<CountryMismatchExportRow> list = new ArrayList<>();

        list.add(row(
                "Zhang Wei", "CRM-1001", "Agent Smith", "CA-01",
                "192.168.1.100", "China", "Japan", "China",
                "IP≠Platform", new BigDecimal("285.14")
        ));

        list.add(row(
                "Sarah Kim", "CRM-1002", "Agent Chen", "CA-02",
                "8.8.8.8", "Japan", "China", "Korea",
                "IP≠Platform", new BigDecimal("-20.00")
        ));

        return list;
    }

    private CountryMismatchExportRow row(String customerName,
                                         String crmNumber,
                                         String agentName,
                                         String commissionAccount,
                                         String ipAddress,
                                         String ipCountry,
                                         String platformCountry,
                                         String crmNationality,
                                         String mismatchType,
                                         BigDecimal profitLoss) {
        CountryMismatchExportRow r = new CountryMismatchExportRow();
        r.setCustomerName(customerName);
        r.setCrmNumber(crmNumber);
        r.setAgentName(agentName);
        r.setCommissionAccount(commissionAccount);
        r.setIpAddress(ipAddress);
        r.setIpCountry(ipCountry);
        r.setPlatformCountry(platformCountry);
        r.setCrmNationality(crmNationality);
        r.setMismatchType(mismatchType);
        r.setProfitLoss(profitLoss);
        return r;
    }

    /** cid */
    public List<DeviceMultiAccountExportRow> mockDeviceMultiAccount(String searchDevice) {

        List<DeviceMultiAccountExportRow> list = new ArrayList<>();

        // 父级：每个 Device 统计“多个账户”
        list.add(deviceRow("DEV-A1B2C3D4E5F6", 5, "United States;Canada", "2024-01-28"));
        list.add(deviceRow("DEV-Z9Y8X7W6V5U4", 2, "China", "2024-01-18"));

        // 筛选只作用在父级 DEVICE 行
        if (searchDevice != null && !searchDevice.isBlank()) {
            String s = searchDevice.trim().toLowerCase();
            list.removeIf(r -> "DEVICE".equals(r.getRowType())
                    && (r.getDeviceId() == null || !r.getDeviceId().toLowerCase().contains(s)));
        }

        // 子级：给每个 DEVICE 追加账户明细
        List<DeviceMultiAccountExportRow> deviceRows = list.stream()
                .filter(r -> "DEVICE".equals(r.getRowType()))
                .toList();

        for (DeviceMultiAccountExportRow dev : deviceRows) {
            String deviceId = dev.getDeviceId();

            if ("DEV-A1B2C3D4E5F6".equals(deviceId)) {
                list.add(accountRow(deviceId, "MT5-100234", "John Smith", "CRM-45678",
                        "Agent Williams", "COM-789", "Sarah Johnson", "Michael Brown",
                        "United States", new BigDecimal("15420.50")));

                list.add(accountRow(deviceId, "MT5-100567", "Emma Davis", "CRM-45892",
                        "Agent Williams", "COM-789", "Sarah Johnson", "Michael Brown",
                        "United States", new BigDecimal("-3240.00")));

                list.add(accountRow(deviceId, "MT5-100789", "Robert Wilson", "CRM-46012",
                        "Agent Martinez", "COM-790", "David Lee", "Michael Brown",
                        "Canada", new BigDecimal("8975.00")));

                list.add(accountRow(deviceId, "MT5-101234", "Lisa Anderson", "CRM-46234",
                        "Agent Williams", "COM-789", "Sarah Johnson", "Michael Brown",
                        "United States", new BigDecimal("22100.00")));

                list.add(accountRow(deviceId, "MT5-101456", "James Taylor", "CRM-46456",
                        "Agent Martinez", "COM-790", "David Lee", "Michael Brown",
                        "Canada", new BigDecimal("-1250.00")));
            }

            if ("DEV-Z9Y8X7W6V5U4".equals(deviceId)) {
                list.add(accountRow(deviceId, "MT5-200001", "Sarah Kim", "CRM-30001",
                        "Agent Chen", "COM-400001", "Sales Anna", "Manager Zhang",
                        "China", new BigDecimal("520.00")));

                list.add(accountRow(deviceId, "MT5-200002", "Zhang Wei", "CRM-30002",
                        "Agent Chen", "COM-400001", "Sales Anna", "Manager Zhang",
                        "China", new BigDecimal("-80.00")));
            }
        }

        return list;
    }

    private DeviceMultiAccountExportRow deviceRow(String deviceId,
                                                  Integer accounts,
                                                  String countries,
                                                  String lastSeen) {
        DeviceMultiAccountExportRow r = new DeviceMultiAccountExportRow();
        r.setRowType("DEVICE");
        r.setDeviceId(deviceId);
        r.setAccounts(accounts);
        r.setCountries(countries);
        r.setLastSeen(lastSeen);
        return r;
    }

    private DeviceMultiAccountExportRow accountRow(String deviceId,
                                                   String tradingAccount,
                                                   String customerName,
                                                   String crmAccount,
                                                   String agent,
                                                   String commissionAcc,
                                                   String sales,
                                                   String salesManager,
                                                   String country,
                                                   BigDecimal pnl) {
        DeviceMultiAccountExportRow r = new DeviceMultiAccountExportRow();
        r.setRowType("ACCOUNT");
        r.setDeviceId(deviceId); // 子行带上 deviceId，方便看归属（不想重复可置空）
        r.setTradingAccount(tradingAccount);
        r.setCustomerName(customerName);
        r.setCrmAccount(crmAccount);
        r.setAgent(agent);
        r.setCommissionAcc(commissionAcc);
        r.setSales(sales);
        r.setSalesManager(salesManager);
        r.setCountry(country);
        r.setPnl(pnl);
        return r;
    }


    /** large transaction */

    public List<LargeTransactionExportRow> mockLargeTransaction(String startDate,
                                                                String endDate,
                                                                String search,
                                                                String sortBy,
                                                                String sortOrder) {

        List<LargeTransactionExportRow> list = new ArrayList<>();

        list.add(row(
                "2026-01-28 10:12:00", "Deposit", new BigDecimal("10000.00"), "USD",
                "MT50001", "Alice", "CRM-001", "Agent A", "CA-01",
                "Sales 1", "Manager X", "JP",
                "Bank Transfer", "Large deposit within 24h"
        ));

        list.add(row(
                "2026-01-28 11:05:00", "Withdrawal", new BigDecimal("8000.00"), "USD",
                "MT50002", "Bob", "CRM-002", "Agent B", "CA-02",
                "Sales 2", "Manager Y", "CN",
                "Crypto", "Large withdrawal"
        ));

        return list;
    }

    private LargeTransactionExportRow row(String time,
                                          String type,
                                          BigDecimal amount,
                                          String currency,
                                          String tradingAccount,
                                          String customerName,
                                          String crmAccount,
                                          String agent,
                                          String commissionAcc,
                                          String sales,
                                          String salesManager,
                                          String country,
                                          String channel,
                                          String remark) {
        LargeTransactionExportRow r = new LargeTransactionExportRow();
        r.setTime(time);
        r.setType(type);
        r.setAmount(amount);
        r.setCurrency(currency);
        r.setTradingAccount(tradingAccount);
        r.setCustomerName(customerName);
        r.setCrmAccount(crmAccount);
        r.setAgent(agent);
        r.setCommissionAcc(commissionAcc);
        r.setSales(sales);
        r.setSalesManager(salesManager);
        r.setCountry(country);
        r.setChannel(channel);
        r.setRemark(remark);
        return r;
    }

    /** Customer High risk*/

    public List<CustomerRiskExportRow> mockCustomerRisk(String riskLevel,
                                                        String startDate,
                                                        String endDate,
                                                        String search,
                                                        String sortBy,
                                                        String sortOrder) {

        List<CustomerRiskExportRow> list = new ArrayList<>();

        list.add(riskRow("Potential High", "John Smith", "2024-02-11",
                new BigDecimal("46101.36"), new BigDecimal("33.05"),
                new BigDecimal("13385.66"), "Agent Chen", "Sales Peter", "China",
                new BigDecimal("306.46"), 86, "Add Risk Record | Add to Whitelist"));

        list.add(riskRow("High Risk", "Emma Davis", "2024-05-03",
                new BigDecimal("1200.00"), new BigDecimal("5.20"),
                new BigDecimal("-3240.00"), "Agent Williams", "Sales Sarah", "United States",
                new BigDecimal("23.15"), 92, "Add Risk Record | Add to Whitelist"));

        list.add(riskRow("Normal", "Zhang Wei", "2024-01-18",
                new BigDecimal("9800.00"), new BigDecimal("12.30"),
                new BigDecimal("15000.00"), "Agent Smith", "Sales Anna", "Japan",
                new BigDecimal("285.14"), 35, "Add Risk Record"));

        // ====== 简单过滤（可选）======
        if (riskLevel != null && !riskLevel.isBlank()) {
            String s = riskLevel.trim().toLowerCase();
            list.removeIf(r -> r.getType() == null || !r.getType().toLowerCase().contains(s));
        }

        if (search != null && !search.isBlank()) {
            String s = search.trim().toLowerCase();
            list.removeIf(r ->
                    (r.getCustomer() == null || !r.getCustomer().toLowerCase().contains(s)) &&
                            (r.getAgent() == null || !r.getAgent().toLowerCase().contains(s)) &&
                            (r.getSales() == null || !r.getSales().toLowerCase().contains(s)) &&
                            (r.getCountry() == null || !r.getCountry().toLowerCase().contains(s))
            );
        }

        // startDate / endDate / sortBy / sortOrder 你后面接数据库再做即可（mock 阶段先不实现）
        return list;
    }

    private CustomerRiskExportRow riskRow(String type,
                                          String customer,
                                          String regDate,
                                          BigDecimal deposit,
                                          BigDecimal lots,
                                          BigDecimal profitLoss,
                                          String agent,
                                          String sales,
                                          String country,
                                          BigDecimal commission,
                                          Integer risk,
                                          String actions) {
        CustomerRiskExportRow r = new CustomerRiskExportRow();
        r.setType(type);
        r.setCustomer(customer);
        r.setRegDate(regDate);
        r.setDeposit(deposit);
        r.setLots(lots);
        r.setProfitLoss(profitLoss);
        r.setAgent(agent);
        r.setSales(sales);
        r.setCountry(country);
        r.setCommission(commission);
        r.setRisk(risk);
        r.setActions(actions);
        return r;
    }


    /** trading behaviour Export*/
    public List<TradingBehaviorExportRow> mockTradingBehavior(String rule,
                                                              String startDate,
                                                              String endDate,
                                                              Double minLotsThreshold,
                                                              Integer minOrdersThreshold,
                                                              Integer minOrdersPerHour,
                                                              Integer minHoldingDays,
                                                              Integer maxExecutionTimeSeconds,
                                                              String search,
                                                              String sortBy,
                                                              String sortOrder) {

        String r = rule == null ? "" : rule.toUpperCase();

        List<TradingBehaviorExportRow> list = new ArrayList<>();

        // 基础信息写死，指标值每次动态生成（所以“会变”）
        list.add(mockOne(r, startDate, endDate,
                "John Smith", "MT5-200000", "BKD-300000", "Cent",
                "Agent Smith", "COM-400000", "Sales Peter", "Manager Williams", "China",
                new BigDecimal("306.46"), new BigDecimal("-4213.793")));

        list.add(mockOne(r, startDate, endDate,
                "Sarah Kim", "MT5-200001", "BKD-300001", "Standard",
                "Agent Chen", "COM-400001", "Sales Anna", "Manager Zhang", "Japan",
                new BigDecimal("422.33"), new BigDecimal("2267.327")));

        list.add(mockOne(r, startDate, endDate,
                "Robert Wilson", "MT5-200002", "BKD-300002", "Cent",
                "Agent Wang", "COM-400002", "Sales Lisa", "Manager Brown", "United States",
                new BigDecimal("160.85"), new BigDecimal("223.023")));

        //  规则筛选：只对当前 rule 的阈值生效；阈值 null => 不筛
        switch (r) {
            case "DAILY_LOTS" -> {
                if (minLotsThreshold != null) {
                    list.removeIf(x -> x.getTotalLots() == null || x.getTotalLots() < minLotsThreshold);
                }
            }
            case "DAILY_ORDERS" -> {
                if (minOrdersThreshold != null) {
                    list.removeIf(x -> x.getTotalOrders() == null || x.getTotalOrders() < minOrdersThreshold);
                }
            }
            case "HOURLY_ORDERS" -> {
                if (minOrdersPerHour != null) {
                    list.removeIf(x -> x.getOrdersPerHour() == null || x.getOrdersPerHour() < minOrdersPerHour);
                }
            }
            case "LONG_HOLDING" -> {
                if (minHoldingDays != null) {
                    list.removeIf(x -> x.getHoldingDays() == null || x.getHoldingDays() < minHoldingDays);
                }
            }
            case "ULTRA_FAST" -> {
                // Max Execution Time (s)：执行时间 <= max 才保留
                if (maxExecutionTimeSeconds != null) {
                    list.removeIf(x -> x.getExecutionTimeSeconds() == null || x.getExecutionTimeSeconds() > maxExecutionTimeSeconds);
                }
            }
            default -> {
                // 未知 rule：不筛
            }
        }

        //  search：按 customerName / tradingAccount / backendAccount contains
        if (search != null && !search.isBlank()) {
            String s = search.trim().toLowerCase();
            list.removeIf(x ->
                    (x.getCustomerName() == null || !x.getCustomerName().toLowerCase().contains(s)) &&
                            (x.getTradingAccount() == null || !x.getTradingAccount().toLowerCase().contains(s)) &&
                            (x.getBackendAccount() == null || !x.getBackendAccount().toLowerCase().contains(s))
            );
        }

        //  给 Excel 展示用字段：metricValue / threshold（你想不导出也行）
        for (TradingBehaviorExportRow x : list) {
            x.setThreshold(thresholdText(r, minLotsThreshold, minOrdersThreshold, minOrdersPerHour, minHoldingDays, maxExecutionTimeSeconds));
            x.setMetricValue(metricText(x, r));
        }

        return list;
    }

    private TradingBehaviorExportRow mockOne(String rule,
                                             String startDate,
                                             String endDate,
                                             String customerName,
                                             String tradingAccount,
                                             String backendAccount,
                                             String group,
                                             String agent,
                                             String commissionAcc,
                                             String sales,
                                             String salesManager,
                                             String country,
                                             BigDecimal commission,
                                             BigDecimal pl) {

        TradingBehaviorExportRow row = new TradingBehaviorExportRow();
        row.setRule(rule);
        row.setStartDate(startDate);
        row.setEndDate(endDate);

        row.setCustomerName(customerName);
        row.setTradingAccount(tradingAccount);
        row.setBackendAccount(backendAccount);
        row.setGroup(group);
        row.setAgent(agent);
        row.setCommissionAcc(commissionAcc);
        row.setSales(sales);
        row.setSalesManager(salesManager);
        row.setCountry(country);
        row.setCommission(commission);
        row.setProfitLoss(pl);

        //  指标值每次都变：只给当前 rule 相关字段赋值
        ThreadLocalRandom rnd = ThreadLocalRandom.current();
        switch (rule) {
            case "DAILY_LOTS" -> row.setTotalLots(round2(rnd.nextDouble(0.0, 120.0)));
            case "DAILY_ORDERS" -> row.setTotalOrders(rnd.nextInt(0, 80));
            case "HOURLY_ORDERS" -> row.setOrdersPerHour(rnd.nextInt(0, 30));
            case "LONG_HOLDING" -> row.setHoldingDays(rnd.nextInt(0, 20));
            case "ULTRA_FAST" -> row.setExecutionTimeSeconds(rnd.nextInt(0, 10));
            default -> row.setTotalLots(round2(rnd.nextDouble(0.0, 120.0)));
        }

        return row;
    }

    private Double round2(double v) {
        return Math.round(v * 100.0) / 100.0;
    }

    private String thresholdText(String rule,
                                 Double minLotsThreshold,
                                 Integer minOrdersThreshold,
                                 Integer minOrdersPerHour,
                                 Integer minHoldingDays,
                                 Integer maxExecutionTimeSeconds) {
        return switch (rule) {
            case "DAILY_LOTS" -> minLotsThreshold == null ? "" : ("minLotsThreshold=" + minLotsThreshold);
            case "DAILY_ORDERS" -> minOrdersThreshold == null ? "" : ("minOrdersThreshold=" + minOrdersThreshold);
            case "HOURLY_ORDERS" -> minOrdersPerHour == null ? "" : ("minOrdersPerHour=" + minOrdersPerHour);
            case "LONG_HOLDING" -> minHoldingDays == null ? "" : ("minHoldingDays=" + minHoldingDays);
            case "ULTRA_FAST" -> maxExecutionTimeSeconds == null ? "" : ("maxExecutionTimeSeconds=" + maxExecutionTimeSeconds);
            default -> "";
        };
    }

    private String metricText(TradingBehaviorExportRow x, String rule) {
        return switch (rule) {
            case "DAILY_LOTS" -> x.getTotalLots() == null ? "" : ("Total Lots=" + x.getTotalLots());
            case "DAILY_ORDERS" -> x.getTotalOrders() == null ? "" : ("Total Orders=" + x.getTotalOrders());
            case "HOURLY_ORDERS" -> x.getOrdersPerHour() == null ? "" : ("Orders/Hour=" + x.getOrdersPerHour());
            case "LONG_HOLDING" -> x.getHoldingDays() == null ? "" : ("Holding Days=" + x.getHoldingDays());
            case "ULTRA_FAST" -> x.getExecutionTimeSeconds() == null ? "" : ("Execution Time=" + x.getExecutionTimeSeconds() + "s");
            default -> "";
        };
    }



    /** Trading Order Details*/

    public List<TradingOrderDetailExportRow> mockTradingOrderDetails(String tradingAccount,
                                                                     String customerName,
                                                                     String startDate,
                                                                     String endDate,
                                                                     String sortBy,
                                                                     String sortOrder) {
        List<TradingOrderDetailExportRow> list = new ArrayList<>();

        list.add(orderRow(customerName, tradingAccount, startDate, endDate,
                "ORDCUST100000-10000", "XAUUSD", "Buy",
                new BigDecimal("4.23"), new BigDecimal("1.32947"), new BigDecimal("1.08983"),
                "2024-01-15 03:44:00", "2024-01-20 12:56:17", "5d 9h 12m",
                new BigDecimal("-1779.072"), new BigDecimal("16.82")));

        list.add(orderRow(customerName, tradingAccount, startDate, endDate,
                "ORDCUST100000-10001", "GBPUSD", "Sell",
                new BigDecimal("2.21"), new BigDecimal("1.11142"), new BigDecimal("1.27602"),
                "2024-01-15 02:02:00", "2024-01-16 12:30:50", "1d 10h 28m",
                new BigDecimal("2267.327"), new BigDecimal("23.15")));

        list.add(orderRow(customerName, tradingAccount, startDate, endDate,
                "ORDCUST100000-10002", "USDJPY", "Sell",
                new BigDecimal("5.06"), new BigDecimal("1.38864"), new BigDecimal("1.18632"),
                "2024-01-15 03:44:00", "2024-01-16 09:46:46", "1d 18h 2m",
                new BigDecimal("223.023"), new BigDecimal("17.13")));

        return list;
    }

    private TradingOrderDetailExportRow orderRow(String customerName,
                                                 String tradingAccount,
                                                 String startDate,
                                                 String endDate,
                                                 String orderId,
                                                 String symbol,
                                                 String type,
                                                 BigDecimal lots,
                                                 BigDecimal openPrice,
                                                 BigDecimal closePrice,
                                                 String openTime,
                                                 String closeTime,
                                                 String duration,
                                                 BigDecimal pl,
                                                 BigDecimal commission) {
        TradingOrderDetailExportRow r = new TradingOrderDetailExportRow();
        r.setCustomerName(customerName);
        r.setTradingAccount(tradingAccount);
        r.setStartDate(startDate);
        r.setEndDate(endDate);
        r.setOrderId(orderId);
        r.setSymbol(symbol);
        r.setType(type);
        r.setLots(lots);
        r.setOpenPrice(openPrice);
        r.setClosePrice(closePrice);
        r.setOpenTime(openTime);
        r.setCloseTime(closeTime);
        r.setDuration(duration);
        r.setProfitLoss(pl);
        r.setCommission(commission);
        return r;
    }


}
