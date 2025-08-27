package com.jobPortal.job_portal.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jobPortal.job_portal.Entity.Payment;

@Repository
public interface PaymentRepository extends JpaRepository<Payment,Long>{
}
