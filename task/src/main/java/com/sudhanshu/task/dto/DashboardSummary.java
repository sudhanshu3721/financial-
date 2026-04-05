package com.sudhanshu.task.dto;
import java.math.BigDecimal;
import java.util.Map;

public class DashboardSummary {
    public BigDecimal totalIncome;
    public BigDecimal totalExpenses;
    public BigDecimal netBalance;
    public Map<String, BigDecimal> categoryTotals;

    public DashboardSummary(BigDecimal income, BigDecimal expenses, Map<String, BigDecimal> categories) {
        this.totalIncome = income;
        this.totalExpenses = expenses;
        this.netBalance = income.subtract(expenses);
        this.categoryTotals = categories;
    }
}