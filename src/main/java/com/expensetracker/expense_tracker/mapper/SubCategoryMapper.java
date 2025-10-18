package com.expensetracker.expense_tracker.mapper;


import com.expensetracker.expense_tracker.dto.SubCategoryDTO;
import com.expensetracker.expense_tracker.entity.CategoryEntity;
import com.expensetracker.expense_tracker.entity.SubCategoryEntity;

import java.util.UUID;

public class SubCategoryMapper {
    public static SubCategoryDTO toDto(SubCategoryEntity entity) {
        return SubCategoryDTO.builder()
                .id(entity.getId())
                .name(entity.getName())
                .description(entity.getDescription())
                .categoryId(entity.getCategory().getId())
                .build();
    }
    public static SubCategoryEntity toEntity(SubCategoryDTO dto, CategoryEntity categoryEntity) {
        return SubCategoryEntity.builder()
                .id(UUID.randomUUID())
                .name(dto.getName())
                .description(dto.getDescription())
                .category(categoryEntity)
                .isDefault(false)
                .build();
    }
}
