package br.com.streamer.atddd.aplicacao.servico;

import br.com.streamer.atddd.aplicacao.contrato.ServicoDeAssinatura;
import br.com.streamer.atddd.aplicacao.dto.RequisicaoAssinatura;
import br.com.streamer.atddd.aplicacao.dto.RespostaAssinatura;
import br.com.streamer.atddd.dominio.assinatura.Assinatura;
import br.com.streamer.atddd.dominio.conta.Usuario;
import br.com.streamer.atddd.infra.repositorio.AssinaturaRepository;
import br.com.streamer.atddd.infra.repositorio.UsuarioRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class ServicoDeAssinaturaImpl implements ServicoDeAssinatura {

    private final UsuarioRepository usuarioRepository;
    private final AssinaturaRepository assinaturaRepository;

    public ServicoDeAssinaturaImpl(UsuarioRepository usuarioRepository, AssinaturaRepository assinaturaRepository) {
        this.usuarioRepository = usuarioRepository;
        this.assinaturaRepository = assinaturaRepository;
    }

    @Override
    @Transactional
    public RespostaAssinatura contratarPlano(RequisicaoAssinatura requisicaoAssinatura) {
        Usuario usuario = usuarioRepository.findById(requisicaoAssinatura.getUsuarioId())
            .orElseThrow(() -> new EntityNotFoundException("Usuario nao encontrado"));

        usuario.ativarPlano(requisicaoAssinatura.getTipoPlano());
        usuarioRepository.save(usuario);

        Assinatura assinatura = new Assinatura(usuario, requisicaoAssinatura.getTipoPlano(), LocalDateTime.now());
        Assinatura assinaturaPersistida = assinaturaRepository.save(assinatura);

        return new RespostaAssinatura(
            assinaturaPersistida.getId(),
            usuario.getId(),
            assinaturaPersistida.getTipoPlano()
        );
    }
}
