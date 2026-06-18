package br.com.streamer.atddd.aplicacao.dto;

public class RespostaTransacao {

    private Long transacaoId;
    private String status;

    public RespostaTransacao(Long transacaoId, String status) {
        this.transacaoId = transacaoId;
        this.status = status;
    }

    public Long getTransacaoId() {
        return transacaoId;
    }

    public String getStatus() {
        return status;
    }
}
