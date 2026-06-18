package br.com.streamer.atddd.aplicacao.servico;

import br.com.streamer.atddd.aplicacao.contrato.ServicoDeConta;
import br.com.streamer.atddd.aplicacao.dto.RequisicaoCriacaoConta;
import br.com.streamer.atddd.aplicacao.dto.RespostaConta;
import br.com.streamer.atddd.dominio.conta.CartaoCredito;
import br.com.streamer.atddd.dominio.conta.Usuario;
import br.com.streamer.atddd.infra.repositorio.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ServicoDeContaImpl implements ServicoDeConta {

    private final UsuarioRepository usuarioRepository;

    public ServicoDeContaImpl(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    @Transactional
    public RespostaConta criarContaComCartao(RequisicaoCriacaoConta requisicaoCriacaoConta) {
        Usuario usuario = new Usuario(requisicaoCriacaoConta.getNome(), requisicaoCriacaoConta.getEmail());

        CartaoCredito cartaoCredito = new CartaoCredito(
            requisicaoCriacaoConta.getNumeroCartao(),
            requisicaoCriacaoConta.getNomeTitularCartao(),
            requisicaoCriacaoConta.getValidadeCartao(),
            requisicaoCriacaoConta.isCartaoAtivo()
        );

        usuario.registrarCartao(cartaoCredito);
        Usuario usuarioPersistido = usuarioRepository.save(usuario);

        return new RespostaConta(
            usuarioPersistido.getId(),
            usuarioPersistido.getNome(),
            usuarioPersistido.getEmail()
        );
    }
}
