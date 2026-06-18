package br.com.streamer.atddd.infra.api;

import br.com.streamer.atddd.aplicacao.contrato.ServicoDeFavoritos;
import br.com.streamer.atddd.aplicacao.dto.RequisicaoFavoritarMusica;
import br.com.streamer.atddd.aplicacao.dto.RespostaUsuario;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/favoritos")
public class FavoritosController {

    private final ServicoDeFavoritos servicoDeFavoritos;

    public FavoritosController(ServicoDeFavoritos servicoDeFavoritos) {
        this.servicoDeFavoritos = servicoDeFavoritos;
    }

    @PostMapping("/musica")
    public ResponseEntity<RespostaUsuario> favoritarMusica(@Valid @RequestBody RequisicaoFavoritarMusica requisicaoFavoritarMusica) {
        RespostaUsuario respostaUsuario = servicoDeFavoritos.favoritarMusica(requisicaoFavoritarMusica);
        return ResponseEntity.ok(respostaUsuario);
    }
}
