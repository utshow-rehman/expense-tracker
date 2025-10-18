package com.expensetracker.expense_tracker.entity;

import jakarta.persistence.*;
import lombok.*;


import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity(name = "category")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CategoryEntity extends BaseEntity {
    @Id
    @Column(nullable=false, updatable = false)
    private UUID id;
    @Column(nullable=false)
    private String name;
    @Column()
    private String description;
    @Column(name = "is_default")
    private boolean isDefault;
    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<SubCategoryEntity> subCategories = new ArrayList<>();
}
