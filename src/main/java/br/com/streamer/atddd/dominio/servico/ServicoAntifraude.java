package br.com.streamer.atddd.dominio.servico;

import br.com.streamer.atddd.dominio.comum.ViolacaoDeNegocioException;
import br.com.streamer.atddd.dominio.conta.Usuario;
import br.com.streamer.atddd.dominio.transacao.Transacao;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class ServicoAntifraude {

    public void validarAutorizacao(Usuario usuario, Transacao transacaoNova, List<Transacao> transacoesDosUltimosDoisMinutos) {
        validarCartaoAtivo(usuario);
        validarAltaFrequencia(transacoesDosUltimosDoisMinutos);
        validarTransacaoDuplicada(transacaoNova, transacoesDosUltimosDoisMinutos);
    }

    private void validarCartaoAtivo(Usuario usuario) {
        if (usuario.getCartaoCredito() == null || !usuario.getCartaoCredito().estaAtivo()) {
            throw new ViolacaoDeNegocioException(
                "cartao-nao-ativo",
                "Nenhuma transacao deve ser aceita quando o cartao nao esta ativo"
            );
        }
    }

    private void validarAltaFrequencia(List<Transacao> transacoesDosUltimosDoisMinutos) {
        int quantidadeTransacoesRecentes = transacoesDosUltimosDoisMinutos.size();

        if (quantidadeTransacoesRecentes >= 3) {
            throw new ViolacaoDeNegocioException(
                "alta-frequencia-pequeno-intervalo",
                "Nao deve haver mais de 3 transacoes em um intervalo de 2 minutos"
            );
        }
    }

    private void validarTransacaoDuplicada(Transacao transacaoNova, List<Transacao> transacoesDosUltimosDoisMinutos) {
        List<Transacao> transacoesSemelhantes = new ArrayList<>();

        for (Transacao transacaoExistente : transacoesDosUltimosDoisMinutos) {
            if (transacaoExistente.possuiMesmoComercianteEValor(transacaoNova)) {
                transacoesSemelhantes.add(transacaoExistente);
            }
        }

        if (transacoesSemelhantes.size() >= 2) {
            throw new ViolacaoDeNegocioException(
                "transacao-duplicada",
                "Nao deve haver mais de 2 transacoes semelhantes em um intervalo de 2 minutos"
            );
        }
    }

    public LocalDateTime calcularInicioDaJanelaDeDoisMinutos(LocalDateTime instanteAtual) {
        if (instanteAtual == null) {
            instanteAtual = LocalDateTime.now();
        }

        return instanteAtual.minusMinutes(2);
    }
}
