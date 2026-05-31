package com.example.it211_session12_bai03.service;

import com.example.it211_session12_bai03.model.Order;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    private OrderService orderService;

    @BeforeEach
    void setUp() {
        orderService = new OrderService();
    }

    @Test
    void getAllOrders_ReturnNonEmptyList() {
        orderService.addOrder(new Order(null, "Alice", "Laptop", 1, 1500.0));
        orderService.addOrder(new Order(null, "Bob", "Mouse", 2, 50.0));

        List<Order> result = orderService.getAllOrders();

        assertFalse(result.isEmpty());
        assertEquals(2, result.size());
    }

    @Test
    void getOrderById_Found() {
        Order saved = orderService.addOrder(new Order(null, "Alice", "Laptop", 1, 1500.0));

        Order result = orderService.getOrderById(saved.getId());

        assertNotNull(result);
        assertEquals("Alice", result.getCustomerName());
        assertEquals("Laptop", result.getProduct());
    }

    @Test
    void getOrderById_NotFound_ThrowException() {
        assertThrows(RuntimeException.class, () -> orderService.getOrderById(999L));
    }

    @Test
    void addOrder_Success() {
        Order order = new Order(null, "Charlie", "Phone", 3, 3000.0);

        Order result = orderService.addOrder(order);

        assertNotNull(result.getId());
        assertEquals(1L, result.getId());
        assertEquals("Charlie", result.getCustomerName());
    }

    @Test
    void updateOrder_Success() {
        Order saved = orderService.addOrder(new Order(null, "Alice", "Laptop", 1, 1500.0));
        Order update = new Order(null, "Alice Updated", "Gaming Laptop", 2, 3000.0);

        Order result = orderService.updateOrder(saved.getId(), update);

        assertEquals("Alice Updated", result.getCustomerName());
        assertEquals("Gaming Laptop", result.getProduct());
        assertEquals(2, result.getQuantity());
        assertEquals(3000.0, result.getTotalAmount());
    }

    @Test
    void deleteOrder_RemovesElement() {
        orderService.addOrder(new Order(null, "Alice", "Laptop", 1, 1500.0));
        orderService.addOrder(new Order(null, "Bob", "Mouse", 2, 50.0));
        int beforeSize = orderService.getAllOrders().size();

        orderService.deleteOrder(1L);
        int afterSize = orderService.getAllOrders().size();

        assertEquals(beforeSize - 1, afterSize);
        assertEquals(1, afterSize);
    }
}
