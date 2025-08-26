package com.customer.service.section15.entity;

import com.customer.service.section15.enums.CustomerStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "consumer")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ConsumerModel {

    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)
    @Column(name = "Id")
    private Long id;

    @Column(name = "customerName")
    private String customerName;

    @Column(name = "age")
    private int age;

    @Column(name = "mobileNumber")
    private String mobileNumber;

    @Column(name = "emailAddress")
    private String emailAddress;

    @Column(name = "address")
    private String address;

    @Column(name = "status")
    @Enumerated(EnumType.STRING)
    private CustomerStatus status;

    @Column(name = "createdDate")
    private LocalDateTime createdDate;

    @Column(name = "updatedDate")
    private LocalDateTime updatedDate;

    @OneToMany(mappedBy = "consumerModel", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderModel> orders;

}
