package br.com.streamer.atddd.aplicacao.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.ArrayList;
import java.util.List;

public class RequisicaoCriacaoPlaylist {

    @NotNull
    private Long usuarioId;

    @NotBlank
    private String nomePlaylist;

    private List<String> identificadoresDeMusicas = new ArrayList<>();

    public Long getUsuarioId() {
        return usuarioId;
    }

    public String getNomePlaylist() {
        return nomePlaylist;
    }

    public List<String> getIdentificadoresDeMusicas() {
        return identificadoresDeMusicas;
    }

    public void setUsuarioId(Long usuarioId) {
        this.usuarioId = usuarioId;
    }

    public void setNomePlaylist(String nomePlaylist) {
        this.nomePlaylist = nomePlaylist;
    }

    public void setIdentificadoresDeMusicas(List<String> identificadoresDeMusicas) {
        this.identificadoresDeMusicas = identificadoresDeMusicas;
    }
}
