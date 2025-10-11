package com.expensetracker.expense_tracker.controller;

import com.expensetracker.expense_tracker.dto.CategoryDTO;
import com.expensetracker.expense_tracker.service.CategoryService;
import com.expensetracker.expense_tracker.service.ICategoryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {
    private final ICategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

   @GetMapping
   public ResponseEntity<List<CategoryDTO>> getAllCategories() {
       return ResponseEntity.ok(categoryService.getCategories());
   }

   @PostMapping
   public ResponseEntity<CategoryDTO> createCategory(@RequestBody CategoryDTO categoryDTO) {
       return ResponseEntity.status(HttpStatus.CREATED).body(categoryService.createCategory(categoryDTO));

   }
   @PutMapping("/{id}")
   public ResponseEntity<CategoryDTO> updateCategory(@PathVariable UUID id, @RequestBody CategoryDTO categoryDTO) {
        return ResponseEntity.ok(categoryService.updateCategory(id, categoryDTO));
   }

}
