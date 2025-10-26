package com.expensetracker.expense_tracker.mapper;
import com.expensetracker.expense_tracker.dto.ExpenseDTO;
import com.expensetracker.expense_tracker.entity.CategoryEntity;
import com.expensetracker.expense_tracker.entity.ExpenseEntity;
import com.expensetracker.expense_tracker.entity.SubCategoryEntity;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class ExpenseMapper {
    private final EntityManager entityManager;

    public ExpenseDTO toDTO(ExpenseEntity e) {
        ExpenseDTO dto = new ExpenseDTO();
        dto.setId(e.getId());
        if (e.getCategory() != null) {
            dto.setCategoryId(e.getCategory().getId());
        }
        if (e.getSubCategory() != null) {
            dto.setSubCategoryId(e.getSubCategory().getId());
        }
        dto.setAmount(e.getAmount());
        dto.setQuantity(e.getQuantity());
        dto.setUnit(e.getUnit());
        dto.setExpenseDate(e.getExpenseDate());
        dto.setPaymentMethod(e.getPaymentMethod());
        dto.setIsRecurring(e.getIsRecurring());
        dto.setRecurringFrequency(e.getRecurringFrequency());
        dto.setNote(e.getNote());
        dto.setAttachmentUrl(e.getAttachmentUrl());
        dto.setCreatedAt(e.getCreatedAt());
        dto.setUpdatedAt(e.getUpdatedAt());
        return dto;
    }

    public ExpenseEntity toEntity(ExpenseDTO dto) {
        ExpenseEntity e = new ExpenseEntity();
        // preserve provided id if present, otherwise generate one
        e.setId(dto.getId() != null ? dto.getId() : UUID.randomUUID());

        // convert UUIDs to entity references
        if (dto.getCategoryId() != null) {
            CategoryEntity categoryRef = entityManager.getReference(CategoryEntity.class, dto.getCategoryId());
            e.setCategory(categoryRef);
        } else {
            e.setCategory(null);
        }

        if (dto.getSubCategoryId() != null) {
            SubCategoryEntity subCategoryRef = entityManager.getReference(SubCategoryEntity.class, dto.getSubCategoryId());
            e.setSubCategory(subCategoryRef);
        } else {
            e.setSubCategory(null);
        }

        e.setAmount(dto.getAmount());
        e.setQuantity(dto.getQuantity());
        e.setUnit(dto.getUnit());
        e.setExpenseDate(dto.getExpenseDate());
        e.setPaymentMethod(dto.getPaymentMethod());
        e.setIsRecurring(dto.getIsRecurring());
        e.setRecurringFrequency(dto.getRecurringFrequency());
        e.setNote(dto.getNote());
        e.setAttachmentUrl(dto.getAttachmentUrl());
        return e;
    }
}
