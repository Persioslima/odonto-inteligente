package com.odonto.inteligente.domain;

import com.odonto.inteligente.enums.SituacaoPaciente;
import com.opencsv.bean.CsvBindByName;
import com.opencsv.bean.CsvDate;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class PacienteDomain {

    @CsvBindByName(column = "idPaciente")
    private String idPaciente;

    @CsvBindByName(column = "nomeCompleto")
    private String nomeCompleto;

    @CsvBindByName(column = "dataNascimento")
    @CsvDate("uuuu-MM-dd")
    private LocalDate dataNascimento;

    @CsvBindByName(column = "telefone")
    private String telefone;

    @CsvBindByName(column = "email")
    private String email;

    @CsvBindByName(column = "cidade")
    private String cidade;

    @CsvBindByName(column = "estado")
    private String estado;

    @CsvBindByName(column = "situacao")
    private SituacaoPaciente situacao;

    @CsvBindByName(column = "dataCadastro")
    @CsvDate("uuuu-MM-dd'T'HH:mm:ss")
    private LocalDateTime dataCadastro;

    @CsvBindByName(column = "idUsuarioCadastro")
    private String idUsuarioCadastro;

    public PacienteDomain() {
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