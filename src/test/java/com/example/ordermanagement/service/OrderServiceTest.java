package com.example.ordermanagement.service;

import com.example.ordermanagement.entity.Order;
import com.example.ordermanagement.exception.ResourceNotFoundException;
import com.example.ordermanagement.service.impl.OrderServiceImpl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class OrderServiceTest {

    private OrderServiceImpl orderService;

    @BeforeEach
    void setUp() throws Exception {

        orderService = new OrderServiceImpl();

        Field ordersField =
                OrderServiceImpl.class.getDeclaredField("orders");

        ordersField.setAccessible(true);

        List<Order> orders =
                (List<Order>) ordersField.get(orderService);

        orders.add(
                new Order(
                        1L,
                        "John",
                        "Laptop",
                        2,
                        2000.0
                )
        );
    }

    // ====================================================
    // 1. getAllOrders_ReturnNonEmptyList
    // ====================================================

    @Test
    void getAllOrders_ReturnNonEmptyList() {

        List<Order> orders =
                orderService.getAllOrders();

        assertFalse(orders.isEmpty());

        assertEquals(1, orders.size());
    }

    // ====================================================
    // 2. getOrderById_Found
    // ====================================================

    @Test
    void getOrderById_Found() {

        Order order =
                orderService.getOrderById(1L);

        assertNotNull(order);

        assertEquals("John",
                order.getCustomerName());
    }

    // ====================================================
    // 3. getOrderById_NotFound_ThrowException
    // ====================================================

    @Test
    void getOrderById_NotFound_ThrowException() {

        assertThrows(
                ResourceNotFoundException.class,
                () -> orderService.getOrderById(99L)
        );
    }

    // ====================================================
    // 4. addOrder_Success
    // ====================================================

    @Test
    void addOrder_Success() {

        Order newOrder = new Order(
                null,
                "Alice",
                "Phone",
                1,
                1000.0
        );

        Order savedOrder =
                orderService.addOrder(newOrder);

        assertNotNull(savedOrder.getId());

        assertEquals("Alice",
                savedOrder.getCustomerName());
    }

    // ====================================================
    // 5. updateOrder_Success
    // ====================================================

    @Test
    void updateOrder_Success() {

        Order updatedOrder = new Order(
                null,
                "Updated User",
                "Tablet",
                5,
                5000.0
        );

        Order result =
                orderService.updateOrder(
                        1L,
                        updatedOrder
                );

        assertEquals(
                "Updated User",
                result.getCustomerName()
        );

        assertEquals(
                "Tablet",
                result.getProduct()
        );
    }

    // ====================================================
    // 6. deleteOrder_RemovesElement
    // ====================================================

    @Test
    void deleteOrder_RemovesElement() {

        orderService.deleteOrder(1L);

        assertEquals(
                0,
                orderService.getAllOrders().size()
        );
    }
}