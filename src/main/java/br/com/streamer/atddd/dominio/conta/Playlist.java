package br.com.streamer.atddd.dominio.conta;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(name = "playlist")
public class Playlist {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    @ElementCollection
    private Set<String> identificadoresDasMusicas = new LinkedHashSet<>();

    public Playlist() {
    }

    public Playlist(String nome) {
        this.nome = nome;
    }

    public void associarUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public void adicionarMusica(String identificadorDaMusica) {
        if (identificadorDaMusica == null || identificadorDaMusica.isBlank()) {
            return;
        }

        identificadoresDasMusicas.add(identificadorDaMusica);
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public Set<String> getIdentificadoresDasMusicas() {
        return identificadoresDasMusicas;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public void setIdentificadoresDasMusicas(Set<String> identificadoresDasMusicas) {
        this.identificadoresDasMusicas = identificadoresDasMusicas;
    }
}
