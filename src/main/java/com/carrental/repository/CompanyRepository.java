package com.carrental.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.carrental.entity.Company;

public interface CompanyRepository extends JpaRepository<Company, Long> {

}