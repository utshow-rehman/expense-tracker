package com.expensetracker.expense_tracker.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;
import org.hibernate.annotations.GenericGenerator;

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
    @Column()
    private boolean is_default;
}
