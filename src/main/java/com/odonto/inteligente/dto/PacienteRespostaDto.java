package com.odonto.inteligente.dto;

import com.odonto.inteligente.enums.SituacaoPaciente;

import java.time.LocalDate;

public record PacienteRespostaDto(
        String idPaciente,
        String nomeCompleto,
        LocalDate dataNascimento,
        String telefone,
        String email,
        String cidade,
        String estado,
        SituacaoPaciente situacao
) {
}
