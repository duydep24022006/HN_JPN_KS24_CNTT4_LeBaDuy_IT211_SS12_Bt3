package com.example.ordermanagement.service.impl;

import com.example.ordermanagement.entity.Order;
import com.example.ordermanagement.exception.ResourceNotFoundException;
import com.example.ordermanagement.service.OrderService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {

    private final List<Order> orders = new ArrayList<>();

    private Long currentId = 1L;

    @Override
    public List<Order> getAllOrders() {
        return orders;
    }

    @Override
    public Order getOrderById(Long id) {

        return orders.stream()
                .filter(order -> order.getId().equals(id))
                .findFirst()
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Order not found with id: " + id
                        ));
    }

    @Override
    public Order addOrder(Order order) {

        order.setId(currentId++);

        orders.add(order);

        return order;
    }

    @Override
    public Order updateOrder(Long id, Order updatedOrder) {

        Order existingOrder = getOrderById(id);

        existingOrder.setCustomerName(
                updatedOrder.getCustomerName()
        );

        existingOrder.setProduct(
                updatedOrder.getProduct()
        );

        existingOrder.setQuantity(
                updatedOrder.getQuantity()
        );

        existingOrder.setTotalAmount(
                updatedOrder.getTotalAmount()
        );

        return existingOrder;
    }

    @Override
    public void deleteOrder(Long id) {

        Order order = getOrderById(id);

        orders.remove(order);
    }
}