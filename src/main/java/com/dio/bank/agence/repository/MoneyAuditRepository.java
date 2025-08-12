package com.dio.bank.agence.repository;

import com.dio.bank.agence.model.MoneyAudit;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface MoneyAuditRepository extends JpaRepository<MoneyAudit, UUID> {
}