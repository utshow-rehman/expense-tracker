package com.expensetracker.expense_tracker.service;

import com.expensetracker.expense_tracker.dto.CategoryDTO;

import java.util.List;
import java.util.UUID;

public interface ICategoryService {
     List<CategoryDTO> getCategories();
     CategoryDTO createCategory(CategoryDTO categoryDTO);
     CategoryDTO updateCategory(UUID id, CategoryDTO categoryDTO);
}
