package br.com.streamer.atddd.dominio.transacao;

import br.com.streamer.atddd.dominio.conta.Usuario;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "transacao")
public class Transacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    private String comerciante;

    private BigDecimal valor;

    private LocalDateTime dataHora;

    public Transacao() {
    }

    public Transacao(Usuario usuario, String comerciante, BigDecimal valor, LocalDateTime dataHora) {
        this.usuario = usuario;
        this.comerciante = comerciante;
        this.valor = valor;
        this.dataHora = dataHora;
    }

    public boolean possuiMesmoComercianteEValor(Transacao outraTransacao) {
        if (outraTransacao == null) {
            return false;
        }

        boolean comercianteIgual = this.comerciante != null && this.comerciante.equalsIgnoreCase(outraTransacao.comerciante);
        boolean valorIgual = this.valor != null && this.valor.compareTo(outraTransacao.valor) == 0;

        return comercianteIgual && valorIgual;
    }

    public Long getId() {
        return id;
    }

    public Usuario getUsuario() {
        return usuario;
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

    public void setId(Long id) {
        this.id = id;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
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
