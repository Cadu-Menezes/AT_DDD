package br.com.streamer.atddd.infra.repositorio;

import br.com.streamer.atddd.dominio.conta.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}
