package com.dio.bank.agence.dto;

import com.dio.bank.agence.model.BankService;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class TransactionRequest {

    @NotBlank
    private String descricao;

    @Min(1)
    private long valor;

    @NotNull
    private BankService servico;

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public long getValor() { return valor; }
    public void setValor(long valor) { this.valor = valor; }

    public BankService getServico() { return servico; }
    public void setServico(BankService servico) { this.servico = servico; }
}

