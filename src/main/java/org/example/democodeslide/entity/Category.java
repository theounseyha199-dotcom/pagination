package org.example.democodeslide.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity(name = "categories") // FIXED: Changed from "products" to "categories"
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;
    private String description;

    // FIXED: Added mappedBy to reference the 'category' field in the Product class
    @OneToMany(mappedBy = "category")
    private List<Product> products;
}