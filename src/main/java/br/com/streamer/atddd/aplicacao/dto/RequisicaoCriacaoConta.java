package br.com.streamer.atddd.aplicacao.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public class RequisicaoCriacaoConta {

    @NotBlank
    private String nome;

    @NotBlank
    @Email
    private String email;

    @NotBlank
    private String numeroCartao;

    @NotBlank
    private String nomeTitularCartao;

    @NotNull
    @FutureOrPresent
    private LocalDate validadeCartao;

    private boolean cartaoAtivo;

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public String getNumeroCartao() {
        return numeroCartao;
    }

    public String getNomeTitularCartao() {
        return nomeTitularCartao;
    }

    public LocalDate getValidadeCartao() {
        return validadeCartao;
    }

    public boolean isCartaoAtivo() {
        return cartaoAtivo;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setNumeroCartao(String numeroCartao) {
        this.numeroCartao = numeroCartao;
    }

    public void setNomeTitularCartao(String nomeTitularCartao) {
        this.nomeTitularCartao = nomeTitularCartao;
    }

    public void setValidadeCartao(LocalDate validadeCartao) {
        this.validadeCartao = validadeCartao;
    }

    public void setCartaoAtivo(boolean cartaoAtivo) {
        this.cartaoAtivo = cartaoAtivo;
    }
}
