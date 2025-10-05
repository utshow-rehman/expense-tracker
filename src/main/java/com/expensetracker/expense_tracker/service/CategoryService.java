package com.expensetracker.expense_tracker.service;

import com.expensetracker.expense_tracker.dto.CategoryDTO;
import com.expensetracker.expense_tracker.entity.CategoryEntity;
import com.expensetracker.expense_tracker.mapper.CategoryMapper;
import com.expensetracker.expense_tracker.repository.CategoryRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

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


}
