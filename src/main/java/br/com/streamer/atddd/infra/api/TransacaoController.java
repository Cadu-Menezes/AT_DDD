package br.com.streamer.atddd.infra.api;

import br.com.streamer.atddd.aplicacao.contrato.ServicoDeAutorizacaoTransacao;
import br.com.streamer.atddd.aplicacao.dto.RequisicaoTransacao;
import br.com.streamer.atddd.aplicacao.dto.RespostaTransacao;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/transacoes")
public class TransacaoController {

    private final ServicoDeAutorizacaoTransacao servicoDeAutorizacaoTransacao;

    public TransacaoController(ServicoDeAutorizacaoTransacao servicoDeAutorizacaoTransacao) {
        this.servicoDeAutorizacaoTransacao = servicoDeAutorizacaoTransacao;
    }

    @PostMapping("/autorizar")
    public ResponseEntity<RespostaTransacao> autorizarTransacao(@Valid @RequestBody RequisicaoTransacao requisicaoTransacao) {
        RespostaTransacao respostaTransacao = servicoDeAutorizacaoTransacao.autorizarTransacao(requisicaoTransacao);
        return ResponseEntity.status(HttpStatus.CREATED).body(respostaTransacao);
    }
}
