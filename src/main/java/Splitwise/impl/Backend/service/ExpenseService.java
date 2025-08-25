package Splitwise.impl.Backend.service;

import Splitwise.impl.Backend.dto.ExpenseRequest;
import Splitwise.impl.Backend.entity.Balance;
import Splitwise.impl.Backend.entity.Expense;
import Splitwise.impl.Backend.repository.BalanceRepository;
import Splitwise.impl.Backend.repository.ExpenseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final BalanceRepository balanceRepository;

    public ExpenseService(ExpenseRepository expenseRepository, BalanceRepository balanceRepository) {
        this.expenseRepository = expenseRepository;
        this.balanceRepository = balanceRepository;
    }

    public Expense createExpense(ExpenseRequest request) {
        // 1. Save expense
        Expense expense = Expense.builder()
                .description(request.getDescription())
                .amount(request.getAmount())
                .paidByUserId(request.getPaidByUserId())
                .groupId(request.getGroupId())
                .participantUserIds(request.getParticipantUserIds())
                .build();
        expenseRepository.save(expense);

        // 2. Split expense equally
        double share = request.getAmount() / request.getParticipantUserIds().size();

        for (String participantId : request.getParticipantUserIds()) {
            if (!participantId.equals(request.getPaidByUserId())) {
                updateBalance(participantId, request.getPaidByUserId(), share);
            }
        }

        return expense;
    }

    private void updateBalance(String fromUser, String toUser, double amount) {
        // Check if balance already exists
        balanceRepository.findByFromUserIdAndToUserId(fromUser, toUser).ifPresentOrElse(
                balance -> {
                    balance.setAmount(balance.getAmount() + amount);
                    balanceRepository.save(balance);
                },
                () -> {
                    Balance newBalance = Balance.builder()
                            .fromUserId(fromUser)
                            .toUserId(toUser)
                            .amount(amount)
                            .build();
                    balanceRepository.save(newBalance);
                }
        );
    }

    public List<Expense> getUserExpenses(String userId) {
        return expenseRepository.findByParticipantUserIdsContaining(userId);
    }

    public List<Balance> getUserBalances(String userId) {
        return balanceRepository.findAll().stream()
                .filter(b -> b.getFromUserId().equals(userId) || b.getToUserId().equals(userId))
                .toList();
    }
}

