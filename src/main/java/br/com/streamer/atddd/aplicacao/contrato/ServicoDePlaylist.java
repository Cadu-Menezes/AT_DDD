package br.com.streamer.atddd.aplicacao.contrato;

import br.com.streamer.atddd.aplicacao.dto.RequisicaoCriacaoPlaylist;
import br.com.streamer.atddd.aplicacao.dto.RespostaPlaylist;

public interface ServicoDePlaylist {

    RespostaPlaylist criarPlaylistComMusicas(RequisicaoCriacaoPlaylist requisicaoCriacaoPlaylist);
}
