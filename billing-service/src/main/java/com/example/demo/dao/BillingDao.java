package com.example.demo.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Billing;

public interface BillingDao  extends JpaRepository<Billing, Long>{

}
