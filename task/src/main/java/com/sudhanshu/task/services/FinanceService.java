package com.sudhanshu.task.services;


import com.sudhanshu.task.Model.*;
import com.sudhanshu.task.Repository.*;
import com.sudhanshu.task.dto.DashboardSummary;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class FinanceService {
    private final FinancialRecordRepository recordRepo;
    private final UserRepository userRepo;

    public FinanceService(FinancialRecordRepository recordRepo, UserRepository userRepo) {
        this.recordRepo = recordRepo;
        this.userRepo = userRepo;
    }

    // Role-Based Access Control Logic
    public void checkAccess(Long userId, String requiredRole) {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + userId));

        if (!user.isActive()) {
            throw new RuntimeException("Access Denied: User account is inactive");
        }

        List<String> roles = Arrays.asList("VIEWER", "ANALYST", "ADMIN");
        if (roles.indexOf(user.getRole()) < roles.indexOf(requiredRole)) {
            throw new RuntimeException("Access Denied: " + user.getRole() + " cannot perform " + requiredRole + " tasks.");
        }
    }

    public DashboardSummary getSummary() {
        List<FinancialRecord> records = recordRepo.findAll();

        BigDecimal income = records.stream()
                .filter(r -> "INCOME".equalsIgnoreCase(r.getType()))
                .map(FinancialRecord::getAmount).reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal expenses = records.stream()
                .filter(r -> "EXPENSE".equalsIgnoreCase(r.getType()))
                .map(FinancialRecord::getAmount).reduce(BigDecimal.ZERO, BigDecimal::add);

        Map<String, BigDecimal> categoryMap = records.stream()
                .collect(Collectors.groupingBy(FinancialRecord::getCategory,
                        Collectors.mapping(FinancialRecord::getAmount, Collectors.reducing(BigDecimal.ZERO, BigDecimal::add))));

        return new DashboardSummary(income, expenses, categoryMap);
    }

    public List<FinancialRecord> getAll() { return recordRepo.findAll(); }
    public FinancialRecord save(FinancialRecord r) { return recordRepo.save(r); }
    public void delete(Long id) { recordRepo.deleteById(id); }
}