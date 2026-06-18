package br.com.streamer.atddd.infra.api;

import br.com.streamer.atddd.aplicacao.contrato.ServicoDeAssinatura;
import br.com.streamer.atddd.aplicacao.dto.RequisicaoAssinatura;
import br.com.streamer.atddd.aplicacao.dto.RespostaAssinatura;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/assinaturas")
public class AssinaturaController {

    private final ServicoDeAssinatura servicoDeAssinatura;

    public AssinaturaController(ServicoDeAssinatura servicoDeAssinatura) {
        this.servicoDeAssinatura = servicoDeAssinatura;
    }

    @PostMapping
    public ResponseEntity<RespostaAssinatura> contratarPlano(@Valid @RequestBody RequisicaoAssinatura requisicaoAssinatura) {
        RespostaAssinatura respostaAssinatura = servicoDeAssinatura.contratarPlano(requisicaoAssinatura);
        return ResponseEntity.status(HttpStatus.CREATED).body(respostaAssinatura);
    }
}
