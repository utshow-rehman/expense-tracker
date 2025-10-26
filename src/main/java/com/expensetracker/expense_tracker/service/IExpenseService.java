package com.expensetracker.expense_tracker.service;
import com.expensetracker.expense_tracker.dto.ExpenseDTO;

import java.util.List;
import java.util.UUID;

public interface IExpenseService {
    List<ExpenseDTO> getExpenses();
    ExpenseDTO createExpense(ExpenseDTO expenseDTO);
    ExpenseDTO updateExpense(UUID id, ExpenseDTO expenseDTO);
}
