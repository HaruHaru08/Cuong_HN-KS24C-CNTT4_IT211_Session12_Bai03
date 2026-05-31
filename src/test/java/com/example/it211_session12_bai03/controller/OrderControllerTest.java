package com.example.it211_session12_bai03.controller;

import com.example.it211_session12_bai03.model.Order;
import com.example.it211_session12_bai03.service.OrderService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.test.web.servlet.setup.MockMvcBuilders.standaloneSetup;

@ExtendWith(MockitoExtension.class)
class OrderControllerTest {

    @Mock
    private OrderService orderService;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = standaloneSetup(new OrderController(orderService)).build();
    }

    @Test
    void getAllOrders_ShouldReturn200AndJsonArray() throws Exception {
        when(orderService.getAllOrders()).thenReturn(List.of(
                new Order(1L, "Alice", "Laptop", 1, 1500.0)
        ));

        mockMvc.perform(get("/api/orders"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].customerName").value("Alice"));
    }

    @Test
    void getOrderById_Found_ShouldReturn200() throws Exception {
        when(orderService.getOrderById(1L)).thenReturn(
                new Order(1L, "Alice", "Laptop", 1, 1500.0)
        );

        mockMvc.perform(get("/api/orders/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.customerName").value("Alice"));
    }

    @Test
    void getOrderById_NotFound_ShouldReturn404() throws Exception {
        when(orderService.getOrderById(999L)).thenThrow(new RuntimeException("Not found"));

        mockMvc.perform(get("/api/orders/999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void addOrder_ShouldReturn201AndContainId() throws Exception {
        Order created = new Order(1L, "Charlie", "Phone", 3, 3000.0);
        when(orderService.addOrder(any(Order.class))).thenReturn(created);

        mockMvc.perform(post("/api/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "customerName": "Charlie",
                                    "product": "Phone",
                                    "quantity": 3,
                                    "totalAmount": 3000.0
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1));
    }
}
