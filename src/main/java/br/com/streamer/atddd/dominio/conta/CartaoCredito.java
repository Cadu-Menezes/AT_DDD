package br.com.streamer.atddd.dominio.conta;

import jakarta.persistence.Embeddable;

import java.time.LocalDate;

@Embeddable
public class CartaoCredito {

    private String numero;
    private String nomeTitular;
    private LocalDate validade;
    private boolean ativo;

    public CartaoCredito() {
    }

    public CartaoCredito(String numero, String nomeTitular, LocalDate validade, boolean ativo) {
        this.numero = numero;
        this.nomeTitular = nomeTitular;
        this.validade = validade;
        this.ativo = ativo;
    }

    public boolean estaAtivo() {
        return ativo;
    }

    public boolean estaValidoNaDataAtual() {
        if (validade == null) {
            return false;
        }

        LocalDate dataAtual = LocalDate.now();
        return !validade.isBefore(dataAtual);
    }

    public String getNumero() {
        return numero;
    }

    public String getNomeTitular() {
        return nomeTitular;
    }

    public LocalDate getValidade() {
        return validade;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public void setNomeTitular(String nomeTitular) {
        this.nomeTitular = nomeTitular;
    }

    public void setValidade(LocalDate validade) {
        this.validade = validade;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }
}
