package com.customer.service.section15.service;

import com.customer.service.section15.request.OrderRequest;
import com.customer.service.section15.response.OrderResponse;

import java.util.List;

public interface OrderService {
    OrderResponse createOrder(OrderRequest request);
    List<OrderResponse> getAllOrders();
}
