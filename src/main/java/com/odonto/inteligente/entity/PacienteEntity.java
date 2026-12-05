package com.odonto.inteligente.entity;

import com.odonto.inteligente.enums.SituacaoPaciente;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Document(collection = "pacientes")
public class PacienteEntity {

    @Id
    private String idPaciente;

    private String nomeCompleto;
    private LocalDate dataNascimento;
    private String telefone;
    private String email;
    private String cidade;
    private String estado;
    private SituacaoPaciente situacao;
    private LocalDateTime dataCadastro;
    private String idUsuarioCadastro;

    public PacienteEntity() {
    }

    public String getIdPaciente() {
        return idPaciente;
    }

    public void setIdPaciente(String idPaciente) {
        this.idPaciente = idPaciente;
    }

    public String getNomeCompleto() {
        return nomeCompleto;
    }

    public void setNomeCompleto(String nomeCompleto) {
        this.nomeCompleto = nomeCompleto;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public SituacaoPaciente getSituacao() {
        return situacao;
    }

    public void setSituacao(SituacaoPaciente situacao) {
        this.situacao = situacao;
    }

    public LocalDateTime getDataCadastro() {
        return dataCadastro;
    }

    public void setDataCadastro(LocalDateTime dataCadastro) {
        this.dataCadastro = dataCadastro;
    }

    public String getIdUsuarioCadastro() {
        return idUsuarioCadastro;
    }

    public void setIdUsuarioCadastro(String idUsuarioCadastro) {
        this.idUsuarioCadastro = idUsuarioCadastro;
    }
}
