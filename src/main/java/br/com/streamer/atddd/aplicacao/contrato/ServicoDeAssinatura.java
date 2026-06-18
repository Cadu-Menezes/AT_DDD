package br.com.streamer.atddd.aplicacao.contrato;

import br.com.streamer.atddd.aplicacao.dto.RequisicaoAssinatura;
import br.com.streamer.atddd.aplicacao.dto.RespostaAssinatura;

public interface ServicoDeAssinatura {

    RespostaAssinatura contratarPlano(RequisicaoAssinatura requisicaoAssinatura);
}
