package com.dio.bank.agence.service;
import com.dio.bank.agence.dto.TransactionRequest;
import com.dio.bank.agence.model.BankService;
import com.dio.bank.agence.model.Money;
import com.dio.bank.agence.model.MoneyAudit;
import com.dio.bank.agence.repository.MoneyAuditRepository;
import com.dio.bank.agence.repository.MoneyRepository;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class TransactionService {

    private final MoneyAuditRepository moneyAuditRepository;
    private final MoneyRepository moneyRepository;

    public TransactionService(MoneyAuditRepository moneyAuditRepository, MoneyRepository moneyRepository) {
        this.moneyAuditRepository = moneyAuditRepository;
        this.moneyRepository = moneyRepository;
    }


    public Money registrarTransacao(String descricao, long valor, BankService servico) {

        // Cria o histórico
        MoneyAudit audit = new MoneyAudit(
                servico,
                descricao,
                OffsetDateTime.now()
        );

        // Cria o objeto Money e associa o histórico
        Money money = new Money(servico, valor);
        money.addHistory(audit);

        // Salva no banco (cascade vai salvar o histórico junto)
        return moneyRepository.save(money);
    }

    public List<Money> listarTransacoes() {
        // Aqui você decide se retorna do banco ou de outra fonte
        return List.of(); // Apenas exemplo
    }
    public List<Money> listarTodos() {
        return moneyRepository.findAll();
    }

    public Optional<Money> buscarPorId(UUID id) {
        return moneyRepository.findById(id);
    }

    public Optional<Money> atualizarTransacao(UUID id, TransactionRequest request) {
        return moneyRepository.findById(id).map(existing -> {
            // atualiza campos
            existing.update(request.getServico(), request.getValor());

            // opcional: registrar um audit de atualização
            MoneyAudit audit = new MoneyAudit(
                    request.getServico(),
                    "Atualização: " + request.getDescricao(),
                    OffsetDateTime.now()
            );
            existing.addHistory(audit);

            // salva e retorna
            return moneyRepository.save(existing);
        });
    }
    public boolean deletarPorId(UUID id) {
        if (moneyRepository.existsById(id)) {
            moneyRepository.deleteById(id);
            return true;
        }
        return false;
    }
}

