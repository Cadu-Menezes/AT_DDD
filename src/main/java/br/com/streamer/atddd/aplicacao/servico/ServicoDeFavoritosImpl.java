package br.com.streamer.atddd.aplicacao.servico;

import br.com.streamer.atddd.aplicacao.contrato.ServicoDeFavoritos;
import br.com.streamer.atddd.aplicacao.dto.RequisicaoFavoritarMusica;
import br.com.streamer.atddd.aplicacao.dto.RespostaUsuario;
import br.com.streamer.atddd.dominio.conta.Usuario;
import br.com.streamer.atddd.infra.repositorio.UsuarioRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ServicoDeFavoritosImpl implements ServicoDeFavoritos {

    private final UsuarioRepository usuarioRepository;

    public ServicoDeFavoritosImpl(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    @Transactional
    public RespostaUsuario favoritarMusica(RequisicaoFavoritarMusica requisicaoFavoritarMusica) {
        Usuario usuario = usuarioRepository.findById(requisicaoFavoritarMusica.getUsuarioId())
            .orElseThrow(() -> new EntityNotFoundException("Usuario nao encontrado"));

        usuario.favoritarMusica(requisicaoFavoritarMusica.getIdentificadorDaMusica());
        Usuario usuarioAtualizado = usuarioRepository.save(usuario);

        return new RespostaUsuario(
            usuarioAtualizado.getId(),
            usuarioAtualizado.getNome(),
            usuarioAtualizado.getEmail(),
            usuarioAtualizado.getIdentificadoresMusicasFavoritas()
        );
    }
}
