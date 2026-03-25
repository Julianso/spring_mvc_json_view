package com.itk.json_view.controller;

import static org.mockito.ArgumentMatchers.eq;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

import com.itk.json_view.common.OrderStatusEnum;
import com.itk.json_view.entity.Order;
import com.itk.json_view.entity.OrderStatus;
import com.itk.json_view.entity.User;
import com.itk.json_view.service.UserService;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.when;
import static org.mockito.ArgumentMatchers.any;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@WebMvcTest(UsersController.class)
class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UserService userService;

    @Test
    void getUserById_OK() throws Exception {
        User user = new User(1L, "Bob", "bob@yahoo.com", "New Jersey", null);
        when(userService.getById(1L)).thenReturn(Optional.of(user));

        mockMvc.perform(get("/api/v1/users/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Bob"))
                .andExpect(jsonPath("$.email").value("bob@yahoo.com"));
    }

    @Test
    void createUser_OK() throws Exception {
        User user = new User(1L, "Bob", "bob@yahoo.com", "New Jersey", null);
        when(userService.create(any(User.class))).thenReturn(user);

        mockMvc.perform(post("/api/v1/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"Bob\", \"email\":\"bob@yahoo.com\", \"city\":\"New Jersey\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Bob"))
                .andExpect(jsonPath("$.email").value("bob@yahoo.com"))
                .andExpect(jsonPath("$.city").value("New Jersey"));
    }

    @Test
    void getUserDetails_OK() throws Exception {
        List<Order> orders = new ArrayList<>();

        orders.add(new Order(1L, 100, Arrays.asList("Salt", "Sugar", "Pepper"), null,
                new OrderStatus(OrderStatusEnum.COMPLETED.getId(), OrderStatusEnum.COMPLETED.getStatus())
        ));

        User user = new User(1L, "John", "john@gmail.com", "New Jersey", orders);
        when(userService.getById(1L)).thenReturn(Optional.of(user));

        mockMvc.perform(get("/api/v1/users/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").exists())
                .andExpect(jsonPath("$.email").exists())
                .andExpect(jsonPath("$.orders").exists());
    }

    @Test
    void getAllUsers_OK() throws Exception {
        List<User> users = Arrays.asList(
                new User(1L, "Bob", "bob@yahoo.com", "New Jersey", null),
                new User(2L, "Alex", "alex@yahoo.com", "New Jersey", null),
                new User(3L, "Greg", "greg@yahoo.com", "New Jersey", null)
        );

        when(userService.findAll()).thenReturn(users);

        mockMvc.perform(get("/api/v1/users/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].name").value("Bob"))
                .andExpect(jsonPath("$[1].id").value(2))
                .andExpect(jsonPath("$[1].name").value("Alex"))
                .andExpect(jsonPath("$[2].id").value(3))
                .andExpect(jsonPath("$[2].name").value("Greg"));
    }

    @Test
    void getUserById_NotFound() throws Exception {
        when(userService.getById(1L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/v1/users/1"))
                .andExpect(status().isNotFound());
    }

    @Test
    void deleteUser_Success() throws Exception {
        mockMvc.perform(delete("/api/v1/users/1"))
                .andExpect(status().isOk());
    }

    @Test
    void updateUser_OK() throws Exception {
        User updatedUser = new User(1L, "Bob", "bob@yahoo.com", "New Jersey", null);
        when(userService.update(eq(1L), any(User.class))).thenReturn(updatedUser);

        mockMvc.perform(put("/api/v1/users/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"Bob\", \"email\":\"bob@yahoo.com\", \"city\":\"New Jersey\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Bob"))
                .andExpect(jsonPath("$.email").value("bob@yahoo.com"))
                .andExpect(jsonPath("$.city").value("New Jersey"));
    }
}