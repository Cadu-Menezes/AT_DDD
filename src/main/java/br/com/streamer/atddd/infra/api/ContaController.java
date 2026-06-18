package br.com.streamer.atddd.infra.api;

import br.com.streamer.atddd.aplicacao.contrato.ServicoDeConta;
import br.com.streamer.atddd.aplicacao.dto.RequisicaoCriacaoConta;
import br.com.streamer.atddd.aplicacao.dto.RespostaConta;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/contas")
public class ContaController {

    private final ServicoDeConta servicoDeConta;

    public ContaController(ServicoDeConta servicoDeConta) {
        this.servicoDeConta = servicoDeConta;
    }

    @PostMapping
    public ResponseEntity<RespostaConta> criarConta(@Valid @RequestBody RequisicaoCriacaoConta requisicaoCriacaoConta) {
        RespostaConta respostaConta = servicoDeConta.criarContaComCartao(requisicaoCriacaoConta);
        return ResponseEntity.status(HttpStatus.CREATED).body(respostaConta);
    }
}
