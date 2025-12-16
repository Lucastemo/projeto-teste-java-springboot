package com.lucastm.projetoteste;

public class LivroNaoEncontradoException extends RuntimeException{

    LivroNaoEncontradoException(String mensagem){
        super(mensagem);
    }
}
