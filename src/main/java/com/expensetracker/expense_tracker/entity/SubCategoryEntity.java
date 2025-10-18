package com.expensetracker.expense_tracker.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.util.UUID;


@Data
@Entity(name = "sub_category")
@Accessors(chain = true)
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SubCategoryEntity extends BaseEntity {
    @Id
    @Column(nullable=false, updatable = false)
    private UUID id;
    private String name;
    private String description;
    @Column(name = "is_default")
    private boolean isDefault;
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", nullable = false)
    private CategoryEntity  category;
}
