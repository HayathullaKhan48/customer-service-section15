package com.customer.service.section15.controller;

import com.customer.service.section15.request.OrderRequest;
import com.customer.service.section15.response.OrderResponse;
import com.customer.service.section15.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/order/v1")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping("/create")
    public OrderResponse createOrder(@RequestBody OrderRequest request) {
        return orderService.createOrder(request);
    }

    @GetMapping("/getAllOrders")
    public List<OrderResponse> getAllOrders() {
        return orderService.getAllOrders();
    }
}