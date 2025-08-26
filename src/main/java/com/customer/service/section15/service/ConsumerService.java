package com.customer.service.section15.service;

import com.customer.service.section15.request.ConsumerRequest;
import com.customer.service.section15.response.ConsumerResponse;

import java.util.List;

public interface ConsumerService {
    ConsumerResponse createConsumer(ConsumerRequest request);
    List<ConsumerResponse> getAllConsumer();
}
