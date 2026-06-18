package br.com.streamer.atddd.dominio.conta;

import br.com.streamer.atddd.dominio.comum.ViolacaoDeNegocioException;
import jakarta.persistence.CascadeType;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(name = "usuario")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String email;

    @Enumerated(EnumType.STRING)
    private TipoPlano planoAtivo;

    @Embedded
    private CartaoCredito cartaoCredito;

    @ElementCollection
    private Set<String> identificadoresMusicasFavoritas = new LinkedHashSet<>();

    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Playlist> playlists = new LinkedHashSet<>();

    public Usuario() {
    }

    public Usuario(String nome, String email) {
        this.nome = nome;
        this.email = email;
    }

    public void registrarCartao(CartaoCredito cartao) {
        this.cartaoCredito = cartao;
    }

    public void ativarPlano(TipoPlano tipoPlano) {
        if (this.planoAtivo != null) {
            throw new ViolacaoDeNegocioException(
                "usuario-ja-possui-plano-ativo",
                "O usuario pode ter somente um plano ativo"
            );
        }

        if (this.cartaoCredito == null || !this.cartaoCredito.estaValidoNaDataAtual()) {
            throw new ViolacaoDeNegocioException(
                "cartao-invalido",
                "O usuario deve ter um cartao de credito valido"
            );
        }

        if (!this.cartaoCredito.estaAtivo()) {
            throw new ViolacaoDeNegocioException(
                "cartao-nao-ativo",
                "Nenhuma transacao deve ser aceita quando o cartao nao esta ativo"
            );
        }

        this.planoAtivo = tipoPlano;
    }

    public void favoritarMusica(String identificadorDaMusica) {
        if (identificadorDaMusica == null || identificadorDaMusica.isBlank()) {
            return;
        }

        this.identificadoresMusicasFavoritas.add(identificadorDaMusica);
    }

    public Playlist criarPlaylist(String nomeDaPlaylist) {
        Playlist novaPlaylist = new Playlist(nomeDaPlaylist);
        novaPlaylist.associarUsuario(this);
        this.playlists.add(novaPlaylist);
        return novaPlaylist;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public TipoPlano getPlanoAtivo() {
        return planoAtivo;
    }

    public CartaoCredito getCartaoCredito() {
        return cartaoCredito;
    }

    public Set<String> getIdentificadoresMusicasFavoritas() {
        return identificadoresMusicasFavoritas;
    }

    public Set<Playlist> getPlaylists() {
        return playlists;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPlanoAtivo(TipoPlano planoAtivo) {
        this.planoAtivo = planoAtivo;
    }

    public void setCartaoCredito(CartaoCredito cartaoCredito) {
        this.cartaoCredito = cartaoCredito;
    }

    public void setIdentificadoresMusicasFavoritas(Set<String> identificadoresMusicasFavoritas) {
        this.identificadoresMusicasFavoritas = identificadoresMusicasFavoritas;
    }

    public void setPlaylists(Set<Playlist> playlists) {
        this.playlists = playlists;
    }
}
