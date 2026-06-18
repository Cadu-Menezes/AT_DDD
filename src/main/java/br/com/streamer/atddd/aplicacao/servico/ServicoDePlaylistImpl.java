package br.com.streamer.atddd.aplicacao.servico;

import br.com.streamer.atddd.aplicacao.contrato.ServicoDePlaylist;
import br.com.streamer.atddd.aplicacao.dto.RequisicaoCriacaoPlaylist;
import br.com.streamer.atddd.aplicacao.dto.RespostaPlaylist;
import br.com.streamer.atddd.dominio.conta.Playlist;
import br.com.streamer.atddd.dominio.conta.Usuario;
import br.com.streamer.atddd.infra.repositorio.PlaylistRepository;
import br.com.streamer.atddd.infra.repositorio.UsuarioRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ServicoDePlaylistImpl implements ServicoDePlaylist {

    private final UsuarioRepository usuarioRepository;
    private final PlaylistRepository playlistRepository;

    public ServicoDePlaylistImpl(UsuarioRepository usuarioRepository, PlaylistRepository playlistRepository) {
        this.usuarioRepository = usuarioRepository;
        this.playlistRepository = playlistRepository;
    }

    @Override
    @Transactional
    public RespostaPlaylist criarPlaylistComMusicas(RequisicaoCriacaoPlaylist requisicaoCriacaoPlaylist) {
        Usuario usuario = usuarioRepository.findById(requisicaoCriacaoPlaylist.getUsuarioId())
            .orElseThrow(() -> new EntityNotFoundException("Usuario nao encontrado"));

        Playlist playlist = usuario.criarPlaylist(requisicaoCriacaoPlaylist.getNomePlaylist());

        for (String identificadorDaMusica : requisicaoCriacaoPlaylist.getIdentificadoresDeMusicas()) {
            playlist.adicionarMusica(identificadorDaMusica);
        }

        Playlist playlistPersistida = playlistRepository.save(playlist);

        return new RespostaPlaylist(
            playlistPersistida.getId(),
            usuario.getId(),
            playlistPersistida.getNome(),
            playlistPersistida.getIdentificadoresDasMusicas()
        );
    }
}
