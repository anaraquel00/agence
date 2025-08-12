package com.dio.bank.agence.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "money_audit")
@Getter
@NoArgsConstructor
public class MoneyAudit {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BankService targetService;

    @Column(nullable = false)
    private String description;

    @Column(nullable = false)
    private OffsetDateTime createdAt;

    @JsonBackReference
    @ManyToOne(fetch = FetchType.LAZY)
    private Money money;

    public MoneyAudit(BankService targetService, String description, OffsetDateTime createdAt) {
        if (targetService == null) throw new IllegalArgumentException("Target service cannot be null");
        this.targetService = targetService;
        this.description = description;
        this.createdAt = createdAt;
    }
}

