package br.com.streamer.atddd.aplicacao.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class RequisicaoTransacao {

    @NotNull
    private Long usuarioId;

    @NotBlank
    private String comerciante;

    @NotNull
    @DecimalMin(value = "0.01")
    private BigDecimal valor;

    private LocalDateTime dataHora;

    public Long getUsuarioId() {
        return usuarioId;
    }

    public String getComerciante() {
        return comerciante;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setUsuarioId(Long usuarioId) {
        this.usuarioId = usuarioId;
    }

    public void setComerciante(String comerciante) {
        this.comerciante = comerciante;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }
}
