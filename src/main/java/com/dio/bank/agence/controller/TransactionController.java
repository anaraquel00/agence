package com.dio.bank.agence.controller;

import com.dio.bank.agence.dto.TransactionRequest;
import com.dio.bank.agence.model.Money;
import com.dio.bank.agence.service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/transacoes")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping
    public ResponseEntity<Money> criar(@Valid @RequestBody TransactionRequest request) {
        Money money = transactionService.registrarTransacao(
                request.getDescricao(),
                request.getValor(),
                request.getServico()
        );
        return ResponseEntity.ok(money);
    }

    @GetMapping
    public List<Money> listarTodos() {
        return transactionService.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Money> getTransactionById(UUID id) {
        // Implementação para buscar uma transação por ID
        return ResponseEntity.ok(new Money());
    }
    @PutMapping("/{id}")
    public ResponseEntity<Money> atualizar(@PathVariable UUID id,
                                           @Valid @RequestBody TransactionRequest request) {
        return transactionService.atualizarTransacao(id, request)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable UUID id) {
        return transactionService.deletarPorId(id)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }



}


