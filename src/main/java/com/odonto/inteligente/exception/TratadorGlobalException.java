package com.odonto.inteligente.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class TratadorGlobalException {

    @ExceptionHandler(PacienteNaoEncontradoException.class)
    public ProblemDetail tratarPacienteNaoEncontrado(PacienteNaoEncontradoException e) {

        var problema = ProblemDetail.forStatus(HttpStatus.NOT_FOUND);

        problema.setTitle("Paciente não encontrado!");
        problema.setDetail(e.getMessage());

        return problema;
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail tratarErroValidacao(
            MethodArgumentNotValidException e) {

        Map<String, String> erros = new LinkedHashMap<>();

        e.getBindingResult()
                .getFieldErrors()
                .forEach(erro->erros.put(
                        erro.getField(),
                        erro.getDefaultMessage()));

        var problema = ProblemDetail.forStatus(HttpStatus.BAD_REQUEST);

        problema.setTitle("Erro de validação!");
        problema.setDetail("Existem campos inválidos na requisição.");
        problema.setProperty("erros", erros);

        return problema;
    }

}
