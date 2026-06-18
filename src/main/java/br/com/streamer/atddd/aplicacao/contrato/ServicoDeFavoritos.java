package br.com.streamer.atddd.aplicacao.contrato;

import br.com.streamer.atddd.aplicacao.dto.RequisicaoFavoritarMusica;
import br.com.streamer.atddd.aplicacao.dto.RespostaUsuario;

public interface ServicoDeFavoritos {

    RespostaUsuario favoritarMusica(RequisicaoFavoritarMusica requisicaoFavoritarMusica);
}
