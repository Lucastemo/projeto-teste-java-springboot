package com.lucastm.projetoteste;

import java.util.HashMap;
import java.util.Map;

public class MultiplosErrosResposta {
    private Integer status;
    private String mensagem;
    private long timestamp;
    private Map<String, String> erros;

    public MultiplosErrosResposta(Integer status, String mensagem) {
        this.status = status;
        this.mensagem = mensagem;
        this.timestamp = System.currentTimeMillis();
        this.erros = new HashMap<>();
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

    public Map<String, String> getErros(){
        return erros;
    }

    public void inserirErro(String campo, String mensagem){
        erros.put(campo, mensagem);
    }
}
