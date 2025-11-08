package com.expensetracker.expense_tracker.service;
import com.expensetracker.expense_tracker.dto.ExpenseDTO;
import com.expensetracker.expense_tracker.dto.PageResponseDTO;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.UUID;

public interface IExpenseService {
    PageResponseDTO<ExpenseDTO> getExpenses(Pageable pageable);
    ExpenseDTO createExpense(ExpenseDTO expenseDTO);
    ExpenseDTO updateExpense(UUID id, ExpenseDTO expenseDTO);
}
