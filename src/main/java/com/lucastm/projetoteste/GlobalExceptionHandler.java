package com.lucastm.projetoteste;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(LivroDuplicadoException.class)
    public ResponseEntity<ErroResposta> tratarErroDeArgumento(LivroDuplicadoException e){
        ErroResposta erro = new ErroResposta(
                HttpStatus.CONFLICT.value(),
                e.getMessage()
        );
        return ResponseEntity.status(HttpStatus.CONFLICT).body(erro);
    }

    @ExceptionHandler(LivroNaoEncontradoException.class)
    public ResponseEntity<ErroResposta> tratarLivroNaoEncontrado(LivroNaoEncontradoException e){
        ErroResposta erro = new ErroResposta(
                HttpStatus.NOT_FOUND.value(),
                e.getMessage()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(erro);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<MultiplosErrosResposta> tratarErroDeValidacao(MethodArgumentNotValidException e){
        MultiplosErrosResposta erro = new MultiplosErrosResposta(
                HttpStatus.BAD_REQUEST.value(),
                "Dados inválidos encontrados"
        );
        for (FieldError error : e.getBindingResult().getFieldErrors()){
            erro.inserirErro(error.getField(), error.getDefaultMessage());
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(erro);
    }
}
