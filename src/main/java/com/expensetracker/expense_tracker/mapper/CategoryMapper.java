package com.expensetracker.expense_tracker.mapper;

import com.expensetracker.expense_tracker.dto.CategoryDTO;
import com.expensetracker.expense_tracker.entity.CategoryEntity;

import java.util.UUID;

public class CategoryMapper {
    public static CategoryDTO toDto(CategoryEntity entity) {
        return CategoryDTO.builder()
                .id(entity.getId())
                .name(entity.getName())
                .description(entity.getDescription())
                .build();
    }
    public static CategoryEntity toEntity(CategoryDTO dto) {
        return CategoryEntity.builder()
                .id(UUID.randomUUID())
                .name(dto.getName())
                .description(dto.getDescription())
                .is_default(false)
                .build();
    }
}
