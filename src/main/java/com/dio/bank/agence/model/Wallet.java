package com.dio.bank.agence.model;

import lombok.Getter;
import lombok.ToString;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.stream.Stream;

@ToString
public abstract class Wallet {

    @Getter
    private final BankService service;

    protected final List<Money> money;

    public Wallet(BankService service, List<Money> money) {
        this.service = service;
        this.money = money;
    }

    /**
     * Gera uma lista de Money com histórico associado.
     */
    protected List<Money> generateMoney(final long amount, final String description) {
        MoneyAudit history = new MoneyAudit(
                service, // BankService
                description,
                OffsetDateTime.now()
        );

        return Stream.generate(() -> {
                    Money m = new Money(service, 1); // cada unidade é 1 "valor"
                    m.addHistory(history);
                    return m;
                })
                .limit(amount)
                .toList();
    }

    /**
     * Retorna a quantidade total de "fundos".
     */
    public long getFunds() {
        return money.size();
    }

    /**
     * Adiciona uma lista de Money a esta carteira e vincula um histórico.
     */
    public void addMoney(final List<Money> moneyList, final BankService service, final String description) {
        MoneyAudit history = new MoneyAudit(
                service,
                description,
                OffsetDateTime.now()
        );

        moneyList.forEach(m -> m.addHistory(history));
        this.money.addAll(moneyList);
    }
}
