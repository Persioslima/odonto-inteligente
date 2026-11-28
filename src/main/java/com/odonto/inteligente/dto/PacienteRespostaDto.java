package com.odonto.inteligente.dto;

import java.time.LocalDate;

public record PacienteRespostaDto(
        String idPaciente,
        String nomeCompleto,
        LocalDate dataNascimento,
        String telefone,
        String email,
        String cidade,
        String estado,
        String situacao
) {
}
