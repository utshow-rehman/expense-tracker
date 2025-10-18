package com.expensetracker.expense_tracker.service;

import com.expensetracker.expense_tracker.dto.SubCategoryDTO;
import com.expensetracker.expense_tracker.entity.CategoryEntity;
import com.expensetracker.expense_tracker.entity.SubCategoryEntity;
import com.expensetracker.expense_tracker.mapper.CategoryMapper;
import com.expensetracker.expense_tracker.mapper.SubCategoryMapper;
import com.expensetracker.expense_tracker.repository.CategoryRepository;
import com.expensetracker.expense_tracker.repository.SubCategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SubCategoryService implements ISubCategoryService{
    private final SubCategoryRepository subCategoryRepository;
    private final CategoryRepository categoryRepository;


    @Override
    public List<SubCategoryDTO> getSubCategories() {
        List<SubCategoryDTO> dtos = new ArrayList<>();
        for (SubCategoryEntity subCategory : subCategoryRepository.findAll()) {
            dtos.add(SubCategoryMapper.toDto(subCategory));
        }
        return dtos;
    }

    @Override
    public SubCategoryDTO createSubCategory(SubCategoryDTO subCategoryDTO) {
        System.out.println(subCategoryDTO.getCategoryId() + "check");
        CategoryEntity category = categoryRepository.findById(subCategoryDTO.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));
        SubCategoryEntity subCategory = SubCategoryMapper.toEntity(subCategoryDTO, category);
        SubCategoryEntity saved = subCategoryRepository.save(subCategory);
        return SubCategoryMapper.toDto(saved);
    }

    @Override
    public  List<SubCategoryDTO> getSubCategoriesByCategoryId(UUID categoryId) {
        List<SubCategoryDTO> dtos = new ArrayList<>();
        for (SubCategoryEntity subCategory :subCategoryRepository.findByCategoryId (categoryId)) {
            dtos.add(SubCategoryMapper.toDto(subCategory));
        }
        return dtos;
    }

    @Override
    public SubCategoryDTO updateSubCategory(SubCategoryDTO subCategoryDTO) {
        SubCategoryEntity existing = subCategoryRepository.findById(subCategoryDTO.getId())
                .orElseThrow(() -> new RuntimeException("Subcategory not found with id " + subCategoryDTO.getId()));
        existing.setName(subCategoryDTO.getName());
        existing.setDescription(subCategoryDTO.getDescription());
        SubCategoryEntity saved = subCategoryRepository.save(existing);
        return SubCategoryMapper.toDto(saved);
    }

}
