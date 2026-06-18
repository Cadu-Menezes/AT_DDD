package br.com.streamer.atddd.aplicacao.contrato;

import br.com.streamer.atddd.aplicacao.dto.RequisicaoCriacaoConta;
import br.com.streamer.atddd.aplicacao.dto.RespostaConta;

public interface ServicoDeConta {

    RespostaConta criarContaComCartao(RequisicaoCriacaoConta requisicaoCriacaoConta);
}
