package com.investment.investment_tracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.investment.investment_tracker.model.Investment;

public interface InvestmentRepository extends JpaRepository<Investment, Long> {
}