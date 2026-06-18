package br.com.streamer.atddd.aplicacao.dto;

import br.com.streamer.atddd.dominio.conta.TipoPlano;
import jakarta.validation.constraints.NotNull;

public class RequisicaoAssinatura {

    @NotNull
    private Long usuarioId;

    @NotNull
    private TipoPlano tipoPlano;

    public Long getUsuarioId() {
        return usuarioId;
    }

    public TipoPlano getTipoPlano() {
        return tipoPlano;
    }

    public void setUsuarioId(Long usuarioId) {
        this.usuarioId = usuarioId;
    }

    public void setTipoPlano(TipoPlano tipoPlano) {
        this.tipoPlano = tipoPlano;
    }
}
