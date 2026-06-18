package br.com.streamer.atddd.aplicacao.servico;

import br.com.streamer.atddd.aplicacao.contrato.ServicoDeAutorizacaoTransacao;
import br.com.streamer.atddd.aplicacao.dto.RequisicaoTransacao;
import br.com.streamer.atddd.aplicacao.dto.RespostaTransacao;
import br.com.streamer.atddd.dominio.conta.Usuario;
import br.com.streamer.atddd.dominio.servico.ServicoAntifraude;
import br.com.streamer.atddd.dominio.transacao.Transacao;
import br.com.streamer.atddd.infra.repositorio.TransacaoRepository;
import br.com.streamer.atddd.infra.repositorio.UsuarioRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ServicoDeAutorizacaoTransacaoImpl implements ServicoDeAutorizacaoTransacao {

    private final UsuarioRepository usuarioRepository;
    private final TransacaoRepository transacaoRepository;
    private final ServicoAntifraude servicoAntifraude;

    public ServicoDeAutorizacaoTransacaoImpl(
        UsuarioRepository usuarioRepository,
        TransacaoRepository transacaoRepository,
        ServicoAntifraude servicoAntifraude
    ) {
        this.usuarioRepository = usuarioRepository;
        this.transacaoRepository = transacaoRepository;
        this.servicoAntifraude = servicoAntifraude;
    }

    @Override
    @Transactional
    public RespostaTransacao autorizarTransacao(RequisicaoTransacao requisicaoTransacao) {
        Usuario usuario = usuarioRepository.findById(requisicaoTransacao.getUsuarioId())
            .orElseThrow(() -> new EntityNotFoundException("Usuario nao encontrado"));

        LocalDateTime dataHoraDaTransacao = requisicaoTransacao.getDataHora();

        if (dataHoraDaTransacao == null) {
            dataHoraDaTransacao = LocalDateTime.now();
        }

        Transacao transacaoNova = new Transacao(
            usuario,
            requisicaoTransacao.getComerciante(),
            requisicaoTransacao.getValor(),
            dataHoraDaTransacao
        );

        LocalDateTime inicioJanelaDeDoisMinutos = servicoAntifraude.calcularInicioDaJanelaDeDoisMinutos(dataHoraDaTransacao);

        List<Transacao> transacoesRecentes = transacaoRepository.findByUsuarioIdAndDataHoraGreaterThanEqual(
            usuario.getId(),
            inicioJanelaDeDoisMinutos
        );

        servicoAntifraude.validarAutorizacao(usuario, transacaoNova, transacoesRecentes);

        Transacao transacaoPersistida = transacaoRepository.save(transacaoNova);

        return new RespostaTransacao(transacaoPersistida.getId(), "APROVADA");
    }
}
