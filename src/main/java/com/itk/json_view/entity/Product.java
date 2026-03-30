package com.itk.json_view.entity;

import com.fasterxml.jackson.annotation.JsonView;
import com.itk.json_view.common.AuthorJsonViews;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "itk_product")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long productId;

    @NotBlank(message = "Product name cannot be empty")
    @Column(unique = true)
    private String name;

    @NotBlank(message = "Product description cannot be empty")
    private String description;

    @Positive(message = "Price should be positive")
    private BigDecimal price;

    @Min(value = 0, message = "Quantity in stock cannot be negative")
    private int quantityInStock;

}
