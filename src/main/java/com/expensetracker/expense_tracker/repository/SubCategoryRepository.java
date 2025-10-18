package com.expensetracker.expense_tracker.repository;

import com.expensetracker.expense_tracker.entity.SubCategoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;


@Repository
public interface SubCategoryRepository extends JpaRepository<SubCategoryEntity, UUID> {
    List<SubCategoryEntity> findByCategoryId(UUID categoryId);
}
