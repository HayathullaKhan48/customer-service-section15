package com.customer.service.section15.service.impl;

import com.customer.service.section15.entity.ConsumerModel;
import com.customer.service.section15.enums.CustomerStatus;
import com.customer.service.section15.mapper.ConsumerMapper;
import com.customer.service.section15.repository.ConsumerRepository;
import com.customer.service.section15.request.ConsumerRequest;
import com.customer.service.section15.response.ConsumerResponse;
import com.customer.service.section15.service.ConsumerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ConsumerServiceImpl implements ConsumerService {

    private final ConsumerRepository consumerRepository;

    @Override
    public ConsumerResponse createConsumer(ConsumerRequest request) {
        ConsumerModel Consumer = ConsumerMapper.toConsumerMapper(request);
        Consumer.setStatus(CustomerStatus.ACTIVE);
        return ConsumerMapper.toConsumerResponse(consumerRepository.save(Consumer));
    }

    @Override
    public List<ConsumerResponse> getAllConsumer() {
        return consumerRepository.findAll()
                .stream()
                .map(ConsumerMapper::toConsumerResponse)
                .collect(Collectors.toList());
    }
}
