package com.expensetracker.expense_tracker.service;

import com.expensetracker.expense_tracker.dto.SubCategoryDTO;

import java.util.List;
import java.util.UUID;

public interface ISubCategoryService {
    List<SubCategoryDTO> getSubCategories();
    SubCategoryDTO createSubCategory(SubCategoryDTO subCategoryDTO);
    List<SubCategoryDTO> getSubCategoriesByCategoryId(UUID categoryId);
    SubCategoryDTO updateSubCategory(SubCategoryDTO subCategoryDTO);
}
