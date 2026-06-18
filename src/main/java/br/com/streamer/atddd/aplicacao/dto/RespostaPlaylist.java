package br.com.streamer.atddd.aplicacao.dto;

import java.util.Set;

public class RespostaPlaylist {

    private Long playlistId;
    private Long usuarioId;
    private String nomePlaylist;
    private Set<String> identificadoresDasMusicas;

    public RespostaPlaylist(Long playlistId, Long usuarioId, String nomePlaylist, Set<String> identificadoresDasMusicas) {
        this.playlistId = playlistId;
        this.usuarioId = usuarioId;
        this.nomePlaylist = nomePlaylist;
        this.identificadoresDasMusicas = identificadoresDasMusicas;
    }

    public Long getPlaylistId() {
        return playlistId;
    }

    public Long getUsuarioId() {
        return usuarioId;
    }

    public String getNomePlaylist() {
        return nomePlaylist;
    }

    public Set<String> getIdentificadoresDasMusicas() {
        return identificadoresDasMusicas;
    }
}
