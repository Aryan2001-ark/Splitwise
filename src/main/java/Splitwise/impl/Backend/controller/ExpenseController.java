package Splitwise.impl.Backend.controller;


import Splitwise.impl.Backend.dto.ExpenseRequest;
import Splitwise.impl.Backend.entity.Expense;
import Splitwise.impl.Backend.repository.ExpenseRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/expenses")
public class ExpenseController {

    private final ExpenseRepository expenseRepository;

    public ExpenseController(ExpenseRepository expenseRepository) {
        this.expenseRepository = expenseRepository;
    }

    @PostMapping
    public Expense createExpense(@RequestBody ExpenseRequest request) {
        Expense expense = new Expense();
        expense.setDescription(request.getDescription());
        expense.setAmount(request.getAmount());
        expense.setPaidByUserId(request.getPaidByUserId());
        expense.setGroupId(request.getGroupId());
        expense.setParticipantUserIds(request.getParticipantUserIds());
        return expenseRepository.save(expense);
    }

    @GetMapping("/{id}")
    public Expense getExpense(@PathVariable String id) {
        return expenseRepository.findById(id).orElse(null);
    }

    @GetMapping("/user/{userId}")
    public List<Expense> getUserExpenses(@PathVariable String userId) {
        return expenseRepository.findByParticipantUserIdsContaining(userId);
    }

    @PutMapping("/{id}")
    public Expense updateExpense(@PathVariable String id, @RequestBody ExpenseRequest request) {
        return expenseRepository.findById(id).map(expense -> {
            expense.setDescription(request.getDescription());
            expense.setAmount(request.getAmount());
            expense.setPaidByUserId(request.getPaidByUserId());
            expense.setGroupId(request.getGroupId());
            expense.setParticipantUserIds(request.getParticipantUserIds());
            return expenseRepository.save(expense);
        }).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void deleteExpense(@PathVariable String id) {
        expenseRepository.deleteById(id);

    }
}

