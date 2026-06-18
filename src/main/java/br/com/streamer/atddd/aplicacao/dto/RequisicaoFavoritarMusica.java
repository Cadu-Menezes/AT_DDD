package br.com.streamer.atddd.aplicacao.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class RequisicaoFavoritarMusica {

    @NotNull
    private Long usuarioId;

    @NotBlank
    private String identificadorDaMusica;

    public Long getUsuarioId() {
        return usuarioId;
    }

    public String getIdentificadorDaMusica() {
        return identificadorDaMusica;
    }

    public void setUsuarioId(Long usuarioId) {
        this.usuarioId = usuarioId;
    }

    public void setIdentificadorDaMusica(String identificadorDaMusica) {
        this.identificadorDaMusica = identificadorDaMusica;
    }
}
