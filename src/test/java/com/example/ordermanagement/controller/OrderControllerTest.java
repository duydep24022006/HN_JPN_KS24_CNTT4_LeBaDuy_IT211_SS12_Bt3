package com.example.ordermanagement.controller;

import com.example.ordermanagement.entity.Order;
import com.example.ordermanagement.exception.ResourceNotFoundException;
import com.example.ordermanagement.service.OrderService;

import com.fasterxml.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;

import org.springframework.boot.test.mock.mockito.MockBean;

import org.springframework.http.MediaType;

import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static javax.swing.UIManager.get;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(OrderController.class)
public class OrderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private OrderService orderService;

    @Autowired
    private ObjectMapper objectMapper;

    // ====================================================
    // GET ALL
    // ====================================================

    @Test
    void getAllOrders_Return200AndJsonArray()
            throws Exception {

        List<Order> orders = List.of(
                new Order(
                        1L,
                        "John",
                        "Laptop",
                        2,
                        2000.0
                )
        );

        when(orderService.getAllOrders())
                .thenReturn(orders);

        mockMvc.perform(
                        get("/api/orders")
                )
                .andExpect(status().isOk())
                .andExpect(
                        jsonPath("$[0].customerName")
                                .value("John")
                );
    }

    // ====================================================
    // GET BY ID FOUND
    // ====================================================

    @Test
    void getOrderById_Found_Return200()
            throws Exception {

        Order order = new Order(
                1L,
                "John",
                "Laptop",
                2,
                2000.0
        );

        when(orderService.getOrderById(1L))
                .thenReturn(order);

        mockMvc.perform(
                        get("/api/orders/1")
                )
                .andExpect(status().isOk())
                .andExpect(
                        jsonPath("$.product")
                                .value("Laptop")
                );
    }

    // ====================================================
    // GET BY ID NOT FOUND
    // ====================================================

    @Test
    void getOrderById_NotFound_Return404()
            throws Exception {

        when(orderService.getOrderById(99L))
                .thenThrow(
                        new ResourceNotFoundException(
                                "Order not found"
                        )
                );

        mockMvc.perform(
                        get("/api/orders/99")
                )
                .andExpect(status().isNotFound());
    }

    // ====================================================
    // POST ORDER
    // ====================================================

    @Test
    void addOrder_Return201AndBodyContainsId()
            throws Exception {

        Order requestOrder = new Order(
                null,
                "Alice",
                "Phone",
                1,
                1000.0
        );

        Order responseOrder = new Order(
                1L,
                "Alice",
                "Phone",
                1,
                1000.0
        );

        when(orderService.addOrder(requestOrder))
                .thenReturn(responseOrder);

        mockMvc.perform(
                        post("/api/orders")
                                .contentType(
                                        MediaType.APPLICATION_JSON
                                )
                                .content(
                                        objectMapper.writeValueAsString(
                                                requestOrder
                                        )
                                )
                )
                .andExpect(status().isCreated())
                .andExpect(
                        jsonPath("$.id")
                                .value(1L)
                );
    }
}