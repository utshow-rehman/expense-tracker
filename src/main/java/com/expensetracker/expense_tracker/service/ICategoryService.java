package com.expensetracker.expense_tracker.service;

import com.expensetracker.expense_tracker.dto.CategoryDTO;

import java.util.List;

public interface ICategoryService {
     List<CategoryDTO> getCategories();
     CategoryDTO createCategory(CategoryDTO categoryDTO);
}
