package com.dio.bank.agence.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "money")
@Getter
@NoArgsConstructor
@ToString
public class Money {

    @Id
    @GeneratedValue
    @Column(columnDefinition = "uuid", updatable = false, nullable = false)
    private UUID id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BankService serviceType;

    @Column(nullable = false)
    private long amount;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "money_id")
    private List<MoneyAudit> history = new ArrayList<>();

    public Money(BankService serviceType, long amount) {
        this.serviceType = serviceType;
        this.amount = amount;
    }

    public void addHistory(MoneyAudit history) {
        this.history.add(history);
    }

    public void update(BankService servico, long valor) {
        if (servico == null) {
            throw new IllegalArgumentException("Service cannot be null");
        }
        this.serviceType = servico;
        this.amount = valor;
    }
}