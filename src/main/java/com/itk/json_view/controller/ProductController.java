package com.itk.json_view.controller;

import com.itk.json_view.common.helpers.JsonHelper;
import com.itk.json_view.entity.Product;
import com.itk.json_view.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;


@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    private final ProductService productService;

    @Autowired
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public List<String> getAll() {
        List<Product> products = productService.findAll();
        return products.stream()
                .map(JsonHelper::toJson)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<String> getById(@PathVariable Long id) {
        Product product = productService.findById(id);
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(JsonHelper.toJson(product));
    }

    @PostMapping
    public ResponseEntity<String> create(@RequestBody String productJson) {
        Product product = JsonHelper.fromJson(Product.class, productJson);
        Product savedProduct = productService.create(product);

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(JsonHelper.toJson(savedProduct));
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> update(@PathVariable Long id, @RequestBody String productJson) {
        Product product = JsonHelper.fromJson(Product.class, productJson);
        Product updatedProduct = productService.update(id, product);

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(JsonHelper.toJson(updatedProduct));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        productService.delete(id);
        return ResponseEntity.ok().build();
    }
}
