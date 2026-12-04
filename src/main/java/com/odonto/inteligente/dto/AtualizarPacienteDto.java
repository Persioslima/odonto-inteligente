package com.odonto.inteligente.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;

import java.time.LocalDate;

public record AtualizarPacienteDto(

        @NotBlank(message = "O nome completo é obrigatório!")
        String nomeCompleto,

        @NotNull(message = "A data de nascimento é obrigatória!")
        @Past(message = "A data de nascimento deve ser anterior a data atual!")
        LocalDate dataNascimento,

        @NotBlank(message = "O número de telefone é obrigatório!")
        String telefone,

        @Email(message = "O email informado é inválido!")
        @NotBlank(message = "O email é obrigatório!")
        String email,

        @NotBlank(message = "A cidade é obrigatória")
        String cidade,

        @NotBlank(message = "O estado é obrigatório")
        String estado) {
}
