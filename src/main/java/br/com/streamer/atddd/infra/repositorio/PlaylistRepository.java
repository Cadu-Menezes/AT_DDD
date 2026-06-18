package br.com.streamer.atddd.infra.repositorio;

import br.com.streamer.atddd.dominio.conta.Playlist;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlaylistRepository extends JpaRepository<Playlist, Long> {
}
