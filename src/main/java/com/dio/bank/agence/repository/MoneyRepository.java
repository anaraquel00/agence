package com.dio.bank.agence.repository;

import com.dio.bank.agence.model.Money;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface MoneyRepository extends JpaRepository<Money, UUID> {
}