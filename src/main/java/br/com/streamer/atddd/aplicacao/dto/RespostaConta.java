package br.com.streamer.atddd.aplicacao.dto;

public class RespostaConta {

    private Long usuarioId;
    private String nome;
    private String email;

    public RespostaConta(Long usuarioId, String nome, String email) {
        this.usuarioId = usuarioId;
        this.nome = nome;
        this.email = email;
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
}
