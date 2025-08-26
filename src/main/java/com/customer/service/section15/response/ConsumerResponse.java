package com.customer.service.section15.response;

import com.customer.service.section15.enums.CustomerStatus;
import lombok.*;

import java.time.LocalDateTime;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ConsumerResponse {
    private Long id;
    private String customerName;
    private int age;
    private String mobileNumber;
    private String emailAddress;
    private String address;
    private CustomerStatus status;
    private LocalDateTime createdDate;
    private LocalDateTime updatedDate;

}
