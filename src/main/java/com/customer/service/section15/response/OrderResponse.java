package com.customer.service.section15.response;

import lombok.*;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class OrderResponse {
    private Long id;
    private String title;
    private String description;
    private Long customerId;
    private String customerName;
    private LocalDateTime createdDate;
    private LocalDateTime updatedDate;

}
