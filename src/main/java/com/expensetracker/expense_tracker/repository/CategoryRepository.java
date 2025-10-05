package com.expensetracker.expense_tracker.repository;

import com.expensetracker.expense_tracker.entity.CategoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CategoryRepository extends JpaRepository<CategoryEntity, UUID> {

}
