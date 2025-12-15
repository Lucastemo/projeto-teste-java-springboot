package com.lucastm.projetoteste;

public class ErroResposta {

    private Integer status;
    private String mensagem;
    private long timestamp;

    public ErroResposta(Integer status, String mensagem) {
        this.status = status;
        this.mensagem = mensagem;
        this.timestamp = System.currentTimeMillis();
    }

    public Integer getStatus() {
        return status;
    }

    public String getMensagem() {
        return mensagem;
    }

    public long getTimestamp() {
        return timestamp;
    }
}
