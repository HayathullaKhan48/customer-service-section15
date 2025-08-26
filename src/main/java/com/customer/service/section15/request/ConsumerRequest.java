package com.customer.service.section15.request;

import lombok.*;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ConsumerRequest {
    private String customerName;
    private int age;
    private String mobileNumber;
    private String emailAddress;
    private String address;
}
