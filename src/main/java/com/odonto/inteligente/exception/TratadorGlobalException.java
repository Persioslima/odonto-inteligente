package com.odonto.inteligente.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class TratadorGlobalException {

    @ExceptionHandler(PacienteNaoEncontradoException.class)
    public ProblemDetail tratarPacienteNaoEncontrado(PacienteNaoEncontradoException e) {

        var problema = ProblemDetail.forStatus(HttpStatus.NOT_FOUND);

        problema.setTitle("Paciente não encontrado!");
        problema.setDetail(e.getMessage());

        return problema;
    }

}
