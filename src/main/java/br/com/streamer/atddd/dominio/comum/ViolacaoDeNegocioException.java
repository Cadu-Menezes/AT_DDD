package br.com.streamer.atddd.dominio.comum;

public class ViolacaoDeNegocioException extends RuntimeException {

    private final String codigoViolacao;

    public ViolacaoDeNegocioException(String codigoViolacao, String mensagem) {
        super(mensagem);
        this.codigoViolacao = codigoViolacao;
    }

    public String getCodigoViolacao() {
        return codigoViolacao;
    }
}
