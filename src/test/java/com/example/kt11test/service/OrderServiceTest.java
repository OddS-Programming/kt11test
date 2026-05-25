package com.example.kt11test.service;

import com.example.kt11test.model.Order;
import com.example.kt11test.repository.OrderRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @InjectMocks
    private OrderService orderService;

    @Test
    void createOrder_shouldSaveOrder_whenOrderIsValid() {
        Order order = new Order();
        order.setAmount(100);
        order.setCustomerName("Test Customer");

        orderService.createOrder(order);

        verify(orderRepository).save(order);
    }

    @Test
    void createOrder_shouldThrowException_whenAmountIsZero() {
        Order order = new Order();
        order.setAmount(0);
        order.setCustomerName("Test Customer");

        assertThrows(IllegalArgumentException.class, () -> orderService.createOrder(order));
    }

    @Test
    void createOrder_shouldThrowException_whenCustomerNameIsEmpty() {
        Order order = new Order();
        order.setAmount(100);
        order.setCustomerName("");

        assertThrows(IllegalArgumentException.class, () -> orderService.createOrder(order));
    }
}
