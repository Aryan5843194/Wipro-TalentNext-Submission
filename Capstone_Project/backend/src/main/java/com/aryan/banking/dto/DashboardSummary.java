package com.aryan.banking.dto;

import java.util.List;
import java.util.Map;

public record DashboardSummary(
        double totalBalance,
        double totalIncome,
        double totalExpenses,
        double savingsRate,
        long totalAccounts,
        long totalCustomers,
        long activeLoans,
        List<Map<String, Object>> spendingByCategory,
        List<Map<String, Object>> monthlyCashflow) {
}
