package br.com.streamer.atddd.infra.api;

import br.com.streamer.atddd.aplicacao.contrato.ServicoDePlaylist;
import br.com.streamer.atddd.aplicacao.dto.RequisicaoCriacaoPlaylist;
import br.com.streamer.atddd.aplicacao.dto.RespostaPlaylist;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/playlists")
public class PlaylistController {

    private final ServicoDePlaylist servicoDePlaylist;

    public PlaylistController(ServicoDePlaylist servicoDePlaylist) {
        this.servicoDePlaylist = servicoDePlaylist;
    }

    @PostMapping
    public ResponseEntity<RespostaPlaylist> criarPlaylist(@Valid @RequestBody RequisicaoCriacaoPlaylist requisicaoCriacaoPlaylist) {
        RespostaPlaylist respostaPlaylist = servicoDePlaylist.criarPlaylistComMusicas(requisicaoCriacaoPlaylist);
        return ResponseEntity.status(HttpStatus.CREATED).body(respostaPlaylist);
    }
}
