package com.itk.json_view.service;

import com.itk.json_view.entity.Order;
import com.itk.json_view.entity.Product;
import com.itk.json_view.exception.orders.OrderNotFoundException;
import com.itk.json_view.exception.orders.ProductNotFoundException;
import com.itk.json_view.repository.OrderRepository;
import com.itk.json_view.repository.ProductRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;


@Service
@Transactional
@AllArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    public List<Order> findAll() {
        return orderRepository.findAll();
    }

    public Order createOrder(Order order) {

        BigDecimal totalPrice = BigDecimal.ZERO;

        for (Product product : order.getProducts()) {

            Product productToUpdate = productRepository.findById(product.getProductId())
                    .orElseThrow(ProductNotFoundException::new);

            BigDecimal total = productToUpdate.getPrice().multiply(
                    BigDecimal.valueOf(productToUpdate.getQuantityInStock()));

            totalPrice = totalPrice.add(total);
        }

        order.setTotalPrice(totalPrice);

        return orderRepository.save(order);
    }

    public Order findById(Long id) {
        return orderRepository.findById(id).orElseThrow(OrderNotFoundException::new);
    }

    public void deleteById(Long id) {
        if(orderRepository.findById(id).isPresent()) {
            orderRepository.deleteById(id);
        } else {
            throw new OrderNotFoundException();
        }
    }
}
