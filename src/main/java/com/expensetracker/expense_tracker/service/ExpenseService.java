package com.expensetracker.expense_tracker.service;
import com.expensetracker.expense_tracker.dto.ExpenseDTO;
import com.expensetracker.expense_tracker.dto.PageResponseDTO;
import com.expensetracker.expense_tracker.entity.CategoryEntity;
import com.expensetracker.expense_tracker.entity.ExpenseEntity;
import com.expensetracker.expense_tracker.entity.SubCategoryEntity;
import com.expensetracker.expense_tracker.mapper.ExpenseMapper;
import com.expensetracker.expense_tracker.repository.ExpenseRepository;
import jakarta.persistence.EntityManager;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class ExpenseService implements IExpenseService{
    private final EntityManager entityManager;
    private final ExpenseRepository expenseRepository;
    private final ExpenseMapper expenseMapper;

    @Override
    public PageResponseDTO<ExpenseDTO> getExpenses(Pageable pageable) {
        Page<ExpenseEntity> expensePage = expenseRepository.findAll(pageable);
        
        List<ExpenseDTO> content = expensePage.getContent()
                .stream()
                .map(expenseMapper::toDTO)
                .collect(Collectors.toList());

        return PageResponseDTO.<ExpenseDTO>builder()
                .content(content)
                .page(expensePage.getNumber())
                .size(expensePage.getSize())
                .totalElements(expensePage.getTotalElements())
                .totalPages(expensePage.getTotalPages())
                .first(expensePage.isFirst())
                .last(expensePage.isLast())
                .hasNext(expensePage.hasNext())
                .hasPrevious(expensePage.hasPrevious())
                .numberOfElements(expensePage.getNumberOfElements())
                .build();
    }

    @Override
    public ExpenseDTO createExpense(ExpenseDTO expenseDTO) {
        ExpenseEntity entity = expenseMapper.toEntity(expenseDTO);
        if (entity.getId() == null) {
            entity.setId(UUID.randomUUID());
        }
        ExpenseEntity saved = expenseRepository.save(entity);
        return expenseMapper.toDTO(saved);
    }

    @Override
    public ExpenseDTO updateExpense(UUID id, ExpenseDTO expenseDTO) {
        ExpenseEntity existing = expenseRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Expense not found: " + id));

        // update mutable fields
        existing.setAmount(expenseDTO.getAmount());
        existing.setQuantity(expenseDTO.getQuantity());
        existing.setUnit(expenseDTO.getUnit());
        existing.setExpenseDate(expenseDTO.getExpenseDate());
        existing.setPaymentMethod(expenseDTO.getPaymentMethod());
        existing.setIsRecurring(expenseDTO.getIsRecurring());
        existing.setRecurringFrequency(expenseDTO.getRecurringFrequency());
        existing.setNote(expenseDTO.getNote());
        existing.setAttachmentUrl(expenseDTO.getAttachmentUrl());

        // update associations
        if (expenseDTO.getCategoryId() != null) {
            CategoryEntity categoryRef = entityManager.getReference(CategoryEntity.class, expenseDTO.getCategoryId());
            existing.setCategory(categoryRef);
        }
        if (expenseDTO.getSubCategoryId() != null) {
            SubCategoryEntity subCategoryRef = entityManager.getReference(SubCategoryEntity.class, expenseDTO.getSubCategoryId());
            existing.setSubCategory(subCategoryRef);
        } else {
            existing.setSubCategory(null);
        }

        ExpenseEntity saved = expenseRepository.save(existing);
        return expenseMapper.toDTO(saved);
    }
}
