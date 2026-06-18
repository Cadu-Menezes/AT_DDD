package br.com.streamer.atddd.aplicacao.dto;

import br.com.streamer.atddd.dominio.conta.TipoPlano;

public class RespostaAssinatura {

    private Long assinaturaId;
    private Long usuarioId;
    private TipoPlano tipoPlano;

    public RespostaAssinatura(Long assinaturaId, Long usuarioId, TipoPlano tipoPlano) {
        this.assinaturaId = assinaturaId;
        this.usuarioId = usuarioId;
        this.tipoPlano = tipoPlano;
    }

    public Long getAssinaturaId() {
        return assinaturaId;
    }

    public Long getUsuarioId() {
        return usuarioId;
    }

    public TipoPlano getTipoPlano() {
        return tipoPlano;
    }
}
