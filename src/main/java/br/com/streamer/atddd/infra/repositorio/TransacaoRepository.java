package br.com.streamer.atddd.infra.repositorio;

import br.com.streamer.atddd.dominio.transacao.Transacao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface TransacaoRepository extends JpaRepository<Transacao, Long> {

    List<Transacao> findByUsuarioIdAndDataHoraGreaterThanEqual(Long usuarioId, LocalDateTime dataHora);
}
