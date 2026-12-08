package com.carrental.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.carrental.entity.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

}