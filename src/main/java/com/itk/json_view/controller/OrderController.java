package com.itk.json_view.controller;

import com.itk.json_view.common.helpers.JsonHelper;
import com.itk.json_view.entity.Order;
import com.itk.json_view.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;


@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {

    private final OrderService orderService;

    @Autowired
    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping
    public ResponseEntity<List<String>> getAll() {
        List<Order> orders = orderService.findAll();
        List<String> jsonOrders = orders.stream()
                .map(JsonHelper::toJson)
                .collect(Collectors.toList());
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(jsonOrders);
    }

    @PostMapping
    public ResponseEntity<String> create(@RequestBody String orderJson) {
        Order order = JsonHelper.fromJson(Order.class, orderJson);
        Order savedOrder = orderService.createOrder(order);
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(JsonHelper.toJson(savedOrder));
    }

    @GetMapping("/{id}")
    public ResponseEntity<String> getById(@PathVariable Long id) {
        Order order = orderService.findById(id);
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(JsonHelper.toJson(order));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        orderService.deleteById(id);
        return ResponseEntity.ok().build();
    }
}
