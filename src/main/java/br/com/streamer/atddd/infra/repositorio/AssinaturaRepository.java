package br.com.streamer.atddd.infra.repositorio;

import br.com.streamer.atddd.dominio.assinatura.Assinatura;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AssinaturaRepository extends JpaRepository<Assinatura, Long> {
}
