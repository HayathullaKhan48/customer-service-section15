package com.customer.service.section15.controller;

import com.customer.service.section15.request.ConsumerRequest;
import com.customer.service.section15.response.ConsumerResponse;
import com.customer.service.section15.service.ConsumerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/consumer/v1")
@RequiredArgsConstructor
public class ConsumerController {
    private final ConsumerService ConsumerService;

    @PostMapping("/create")
    public ConsumerResponse createConsumer(@RequestBody ConsumerRequest request) {
        return ConsumerService.createConsumer(request);
    }

    @GetMapping("/getAllConsumer")
    public List<ConsumerResponse> getAllConsumer() {
        return ConsumerService.getAllConsumer();
    }
}
