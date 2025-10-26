package com.expensetracker.expense_tracker.dto;

import com.expensetracker.expense_tracker.enums.PaymentMethod;
import com.expensetracker.expense_tracker.enums.Unit;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ExpenseDTO {
    private UUID id;

    @NotNull(message = "Category id is required")
    private UUID categoryId;

    private UUID subCategoryId;

    @NotNull(message = "Amount is required")
    private BigDecimal amount;

    private BigDecimal quantity;

    private Unit unit;

    @NotNull(message = "Expense date is required")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate expenseDate;

    private PaymentMethod paymentMethod;

    private Boolean isRecurring;

    private String recurringFrequency;

    @Size(max = 1000, message = "Note must not exceed {max} characters")
    private String note;

    @Size(max = 500)
    private String attachmentUrl;

    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Instant createdAt;

    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Instant updatedAt;
}
