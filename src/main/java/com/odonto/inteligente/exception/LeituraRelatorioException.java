package com.odonto.inteligente.exception;

public class LeituraRelatorioException extends RuntimeException{

    public LeituraRelatorioException(String message, Throwable causa) {
        super(message, causa);
    }
}
