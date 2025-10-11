package com.expensetracker.expense_tracker.service;

import com.expensetracker.expense_tracker.dto.CategoryDTO;
import com.expensetracker.expense_tracker.entity.CategoryEntity;
import com.expensetracker.expense_tracker.mapper.CategoryMapper;
import com.expensetracker.expense_tracker.repository.CategoryRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@AllArgsConstructor
public class CategoryService implements ICategoryService {

    private CategoryRepository categoryRepository;

    @Override
    public List<CategoryDTO> getCategories() {
        List<CategoryDTO> dtos = new ArrayList<>();
        for (CategoryEntity category : categoryRepository.findAll()) {
            dtos.add(CategoryMapper.toDto(category));
        }
        return dtos;
    }

    @Override
    public CategoryDTO createCategory(CategoryDTO categoryDTO) {
        CategoryEntity category = CategoryMapper.toEntity(categoryDTO);
        CategoryEntity saved = categoryRepository.save(category);
        return CategoryMapper.toDto(saved);
    }

    @Override
    public CategoryDTO updateCategory(UUID id, CategoryDTO categoryDTO) {
        CategoryEntity existing = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found with id " + id));

        existing.setName(categoryDTO.getName());
        existing.setDescription(categoryDTO.getDescription());
        CategoryEntity saved = categoryRepository.save(existing);
        return CategoryMapper.toDto(saved);
    }


}
