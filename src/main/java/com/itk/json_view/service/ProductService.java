package com.itk.json_view.service;

import com.itk.json_view.entity.Product;
import com.itk.json_view.exception.orders.ProductAlreadyExistsException;
import com.itk.json_view.exception.orders.ProductNotFoundException;
import com.itk.json_view.repository.ProductRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
@Transactional
public class ProductService {

    private final ProductRepository productRepository;

    public List<Product> findAll() {
        return productRepository.findAll();
    }

    public Product findById(Long id) {
        return productRepository.findById(id).orElseThrow(ProductNotFoundException::new);
    }

    public Product create(Product product) {
        if (productRepository.findByName(product.getName()).isEmpty()) {
            return productRepository.save(product);
        } else {
            throw new ProductAlreadyExistsException();
        }
    }

    public Product update(Long id, Product productDTO) {

        Product product = productRepository.findById(id).orElseThrow(ProductNotFoundException::new);

        product.setName(productDTO.getName());
        product.setDescription(productDTO.getDescription());
        product.setPrice(productDTO.getPrice());
        product.setQuantityInStock(productDTO.getQuantityInStock());

        return productRepository.save(product);
    }

    public void delete(Long id) {
        if(productRepository.findById(id).isPresent()) {
            productRepository.deleteById(id);
        } else {
            throw new ProductNotFoundException();
        }
    }
}
