package com.aryan.banking.controller;

import com.aryan.banking.dto.BudgetRequest;
import com.aryan.banking.dto.GoalRequest;
import com.aryan.banking.dto.MoneyRequest;
import com.aryan.banking.model.Budget;
import com.aryan.banking.model.SavingsGoal;
import com.aryan.banking.service.BankingService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class BudgetGoalController {

    private final BankingService bankingService;

    public BudgetGoalController(BankingService bankingService) {
        this.bankingService = bankingService;
    }

    @GetMapping("/budgets")
    public List<Budget> getBudgets() {
        return bankingService.getAllBudgets();
    }

    @PostMapping("/budgets")
    @ResponseStatus(HttpStatus.CREATED)
    public Budget createBudget(@Valid @RequestBody BudgetRequest request) {
        return bankingService.createBudget(request);
    }

    @PutMapping("/budgets/{id}")
    public Budget updateBudget(@PathVariable Long id, @Valid @RequestBody BudgetRequest request) {
        return bankingService.updateBudget(id, request);
    }

    @GetMapping("/goals")
    public List<SavingsGoal> getGoals() {
        return bankingService.getAllGoals();
    }

    @PostMapping("/goals")
    @ResponseStatus(HttpStatus.CREATED)
    public SavingsGoal createGoal(@Valid @RequestBody GoalRequest request) {
        return bankingService.createGoal(request);
    }

    @PostMapping("/goals/{id}/add")
    public SavingsGoal addToGoal(@PathVariable Long id, @Valid @RequestBody MoneyRequest request) {
        return bankingService.addToGoal(id, request.amount());
    }
}
