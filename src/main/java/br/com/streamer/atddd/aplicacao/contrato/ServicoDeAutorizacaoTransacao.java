package br.com.streamer.atddd.aplicacao.contrato;

import br.com.streamer.atddd.aplicacao.dto.RequisicaoTransacao;
import br.com.streamer.atddd.aplicacao.dto.RespostaTransacao;

public interface ServicoDeAutorizacaoTransacao {

    RespostaTransacao autorizarTransacao(RequisicaoTransacao requisicaoTransacao);
}
