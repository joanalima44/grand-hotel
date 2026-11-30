package com.hotel.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.resource.NoResourceFoundException;

@RestControllerAdvice
public class GlobalExceptionHandler {

private static final Logger logger =
        LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(RecursoException.class)
    public ResponseEntity<Map<String, Object>> tratarNaoEncontrado(
            RecursoException ex) {

        return criarResposta(
                HttpStatus.NOT_FOUND,
                ex.getMessage()
        );
    }

    @ExceptionHandler(ConflitoException.class)
    public ResponseEntity<Map<String, Object>> tratarConflito(
            ConflitoException ex) {

        return criarResposta(
                HttpStatus.CONFLICT,
                ex.getMessage()
        );
    }

    @ExceptionHandler(RegraException.class)
    public ResponseEntity<Map<String, Object>> tratarRegra(
            RegraException ex) {

        return criarResposta(
                HttpStatus.BAD_REQUEST,
                ex.getMessage()
        );
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> tratarValidacao(
            MethodArgumentNotValidException ex) {

        Map<String, String> erros = new HashMap<>();

        ex.getBindingResult().getFieldErrors().forEach(erro ->
                erros.put(erro.getField(), erro.getDefaultMessage())
        );

        Map<String, Object> resposta = new HashMap<>();
        resposta.put("status", 400);
        resposta.put("erro", "Erro de validação");
        resposta.put("mensagens", erros);
        resposta.put("dataHora", LocalDateTime.now());

        return ResponseEntity.badRequest().body(resposta);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String, Object>> tratarJsonInvalido(
            HttpMessageNotReadableException ex) {

        return criarResposta(
                HttpStatus.BAD_REQUEST,
                "JSON inválido ou valor informado incorretamente"
        );
    }

    @ExceptionHandler(Exception.class)
        public ResponseEntity<Map<String, Object>> tratarErroGeral(
                Exception ex) {

        logger.error("Erro interno no servidor", ex);

        return criarResposta(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Ocorreu um erro interno no servidor"
        );

    }

    @ExceptionHandler(NoResourceFoundException.class)
        public ResponseEntity<Void> tratarRecursoNaoEncontrado(
                NoResourceFoundException ex) {

                return ResponseEntity.notFound().build();
        }

    private ResponseEntity<Map<String, Object>> criarResposta(
            HttpStatus status, String mensagem) {

        Map<String, Object> resposta = new HashMap<>();

        resposta.put("status", status.value());
        resposta.put("erro", status.getReasonPhrase());
        resposta.put("mensagem", mensagem);
        resposta.put("dataHora", LocalDateTime.now());

        return ResponseEntity.status(status).body(resposta);
    }
}