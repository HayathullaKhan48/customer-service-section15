package com.customer.service.section15.request;

import lombok.*;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderRequest {

    private String title;
    private String description;
    private Long consumerId;
}
