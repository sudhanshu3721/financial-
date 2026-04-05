package com.sudhanshu.task.controllers;

import com.sudhanshu.task.Model.FinancialRecord;
import com.sudhanshu.task.services.FinanceService;
import com.sudhanshu.task.dto.DashboardSummary;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/finance")
public class FinanceController {

    private final FinanceService service;

    // Dependency Injection via Constructor
    public FinanceController(FinanceService service) {
        this.service = service;
    }

    /**
     * Requirement 2: Viewing Records
     * Allowed for: VIEWER, ANALYST, ADMIN
     */
    @GetMapping("/records")
    public List<FinancialRecord> getRecords(@RequestParam Long userId) {
        service.checkAccess(userId, "VIEWER");
        return service.getAll();
    }

    /**
     * Requirement 3: Dashboard Summary
     * Allowed for: ANALYST, ADMIN
     */
    @GetMapping("/summary")
    public DashboardSummary getSummary(@RequestParam Long userId) {
        service.checkAccess(userId, "ANALYST");
        return service.getSummary();
    }

    /**
     * Requirement 2 & 4: Creating Records
     * Allowed for: ADMIN only
     */
    @PostMapping("/records")
    public FinancialRecord createRecord(@RequestParam Long userId, @Valid @RequestBody FinancialRecord record) {
        service.checkAccess(userId, "ADMIN");
        return service.save(record);
    }

    /**
     * Requirement 2 & 4: Deleting Records
     * Allowed for: ADMIN only
     */
    @DeleteMapping("/records/{id}")
    public String deleteRecord(@RequestParam Long userId, @PathVariable Long id) {
        service.checkAccess(userId, "ADMIN");
        service.delete(id);
        return "Record with ID " + id + " has been deleted successfully.";
    }
}