package com.itk.json_view.controller;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.itk.json_view.common.OrderStatusEnum;
import com.itk.json_view.common.helpers.JsonHelper;
import com.itk.json_view.entity.Order;
import com.itk.json_view.entity.OrderStatus;
import com.itk.json_view.service.OrderService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.Arrays;
import java.util.List;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.stream.Collectors;


class OrderControllerTest {

    private MockMvc mockMvc;

    @Mock
    private OrderService orderService;

    @InjectMocks
    private OrderController orderController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(orderController).build();
    }

    @Test
    void getAllOrders_shouldReturnJsonList() throws Exception {

        OrderStatus status1 = new OrderStatus(OrderStatusEnum.COMPLETED.getId(), OrderStatusEnum.COMPLETED.getStatus());
        Order order1 = new Order(1L, null, LocalDateTime.now(), "Address 1", status1, BigDecimal.TEN, null);

        OrderStatus status2 = new OrderStatus(OrderStatusEnum.DELIVERY.getId(), OrderStatusEnum.DELIVERY.getStatus());
        Order order2 = new Order(2L, null, LocalDateTime.now(), "Address 2", status2, BigDecimal.TEN, null);

        List<Order> orders = Arrays.asList(order1, order2);
        when(orderService.findAll()).thenReturn(orders);

        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());

        List<String> expectedJsonOrders = orders.stream()
                .map(JsonHelper::toJson)
                .collect(Collectors.toList());

        mockMvc.perform(get("/api/v1/orders"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(content().json(objectMapper.writeValueAsString(expectedJsonOrders)));
    }

    @Test
    void createOrder_shouldReturnSavedOrder() throws Exception {

        OrderStatus status = new OrderStatus(OrderStatusEnum.COMPLETED.getId(), OrderStatusEnum.COMPLETED.getStatus());
        Order order = new Order(1L, null, LocalDateTime.now(), "Address 1", status, BigDecimal.TEN, null);

        String orderJson = JsonHelper.toJson(order);

        when(orderService.createOrder(any(Order.class))).thenReturn(order);

        mockMvc.perform(post("/api/v1/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(orderJson))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(content().json(orderJson));
    }

    @Test
    void getOrderById_shouldReturnOrder_whenOrderExists() throws Exception {

        OrderStatus status = new OrderStatus(OrderStatusEnum.COMPLETED.getId(), OrderStatusEnum.COMPLETED.getStatus());
        Order order = new Order(1L, null, LocalDateTime.now(), "Address 1", status, BigDecimal.TEN, null);

        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
        String orderJson = objectMapper.writeValueAsString(order);

        when(orderService.findById(1L)).thenReturn(order);

        mockMvc.perform(get("/api/v1/orders/1"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(content().json(orderJson));
    }

    @Test
    void deleteOrder_shouldReturnOk_whenOrderExists() throws Exception {
        mockMvc.perform(delete("/api/v1/orders/1"))
                .andExpect(status().isOk());

        verify(orderService).deleteById(1L);
    }
}