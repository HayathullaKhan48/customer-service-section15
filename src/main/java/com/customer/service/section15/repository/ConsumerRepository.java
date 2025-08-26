package com.customer.service.section15.repository;

import com.customer.service.section15.entity.ConsumerModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConsumerRepository extends JpaRepository<ConsumerModel, Long> {
}
