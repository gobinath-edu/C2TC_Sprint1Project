package com.mallfusion.customerservicefusionproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.mallfusion.customerservicefusionproject.entity.CustomerFusion;

public interface CustomerFusionRepository extends JpaRepository<CustomerFusion, Long> {
}