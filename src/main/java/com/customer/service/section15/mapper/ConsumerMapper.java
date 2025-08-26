package com.customer.service.section15.mapper;

import com.customer.service.section15.entity.ConsumerModel;
import com.customer.service.section15.entity.OrderModel;
import com.customer.service.section15.request.ConsumerRequest;
import com.customer.service.section15.request.OrderRequest;
import com.customer.service.section15.response.ConsumerResponse;
import com.customer.service.section15.response.OrderResponse;

import java.time.LocalDateTime;

public class ConsumerMapper {

    public static ConsumerModel toConsumerMapper(ConsumerRequest request) {
        return ConsumerModel.builder()
                .customerName(request.getCustomerName())
                .age(request.getAge())
                .mobileNumber(request.getMobileNumber())
                .emailAddress(request.getEmailAddress())
                .address(request.getAddress())
                .createdDate(LocalDateTime.now())
                .updatedDate(LocalDateTime.now())
                .build();
    }

    public static ConsumerResponse toConsumerResponse(ConsumerModel model) {
        return ConsumerResponse.builder()
                .id(model.getId())
                .customerName(model.getCustomerName())
                .age(model.getAge())
                .mobileNumber(model.getMobileNumber())
                .emailAddress(model.getEmailAddress())
                .address(model.getAddress())
                .status(model.getStatus())
                .createdDate(model.getCreatedDate())
                .updatedDate(model.getUpdatedDate())
                .build();
    }

    public static OrderModel toOrderEntity(OrderRequest request, ConsumerModel Consumer) {
        return OrderModel.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .createdDate(LocalDateTime.now())
                .updatedDate(LocalDateTime.now())
                .consumerModel(Consumer)
                .build();
    }

    public static OrderResponse toOrderResponse(OrderModel model) {
        return OrderResponse.builder()
                .id(model.getId())
                .title(model.getTitle())
                .description(model.getDescription())
                .createdDate(model.getCreatedDate())
                .updatedDate(model.getUpdatedDate())
                .customerId(model.getConsumerModel().getId())
                .customerName(model.getConsumerModel().getCustomerName())
                .build();
    }
}
