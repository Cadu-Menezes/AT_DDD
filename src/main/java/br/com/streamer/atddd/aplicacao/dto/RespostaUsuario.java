package br.com.streamer.atddd.aplicacao.dto;

import java.util.Set;

public class RespostaUsuario {

    private Long usuarioId;
    private String nome;
    private String email;
    private Set<String> musicasFavoritas;

    public RespostaUsuario(Long usuarioId, String nome, String email, Set<String> musicasFavoritas) {
        this.usuarioId = usuarioId;
        this.nome = nome;
        this.email = email;
        this.musicasFavoritas = musicasFavoritas;
    }

    public Long getUsuarioId() {
        return usuarioId;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public Set<String> getMusicasFavoritas() {
        return musicasFavoritas;
    }
}
