package com.expensetracker.expense_tracker.controller;

import com.expensetracker.expense_tracker.dto.SubCategoryDTO;
import com.expensetracker.expense_tracker.service.ISubCategoryService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/sub-categories")
public class SubCategoryController {

    private final ISubCategoryService subCategoryService;

    public SubCategoryController(ISubCategoryService subCategoryService) {
        this.subCategoryService = subCategoryService;
    }

    @GetMapping
    @Operation(summary = "Get All Sub category")
    public ResponseEntity<List<SubCategoryDTO>> getAllSubCategories() {
        return ResponseEntity.ok(subCategoryService.getSubCategories());
    }

    @GetMapping("/by-category/{categoryId}")
    @Operation(summary = "Get All Sub-Category by id")
    public ResponseEntity<List<SubCategoryDTO>> getSubCategoriesByCategoryId(@PathVariable UUID categoryId) {
        return ResponseEntity.ok(subCategoryService.getSubCategoriesByCategoryId(categoryId));
    }

    @PostMapping
    @Operation(summary = "Create Sub category")
    public ResponseEntity<SubCategoryDTO> createSubCategory(@RequestBody SubCategoryDTO subCategoryDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(subCategoryService.createSubCategory(subCategoryDTO));

    }

    @PutMapping
    @Operation(summary = "Update Sub category")
    public ResponseEntity<SubCategoryDTO> updateSubCategory(@RequestBody SubCategoryDTO subCategoryDTO) {
        return ResponseEntity.status(HttpStatus.OK).body(subCategoryService.updateSubCategory(subCategoryDTO));

    }



}
