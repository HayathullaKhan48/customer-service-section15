package com.customer.service.section15.service.impl;

import com.customer.service.section15.entity.ConsumerModel;
import com.customer.service.section15.entity.OrderModel;
import com.customer.service.section15.mapper.ConsumerMapper;
import com.customer.service.section15.repository.ConsumerRepository;
import com.customer.service.section15.repository.OrderRepository;
import com.customer.service.section15.request.OrderRequest;
import com.customer.service.section15.response.OrderResponse;
import com.customer.service.section15.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final ConsumerRepository consumerRepository;

    @Override
    public OrderResponse createOrder(OrderRequest request) {
        ConsumerModel customer = consumerRepository.findById(request.getConsumerId())
                .orElseThrow(() -> new RuntimeException("Customer not found"));
        OrderModel order = ConsumerMapper.toOrderEntity(request, customer);
        return ConsumerMapper.toOrderResponse(orderRepository.save(order));
    }

    @Override
    public List<OrderResponse> getAllOrders() {
        return orderRepository.findAll()
                .stream()
                .map(ConsumerMapper::toOrderResponse)
                .collect(Collectors.toList());
    }
}
