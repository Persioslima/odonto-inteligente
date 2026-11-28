package com.odonto.inteligente.service;

import com.odonto.inteligente.domain.PacienteDomain;
import com.odonto.inteligente.dto.PacienteRespostaDto;
import com.odonto.inteligente.entity.PacienteEntity;
import com.odonto.inteligente.exception.PacienteNaoEncontradoException;
import com.odonto.inteligente.repository.PacienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PacienteService {

    private final RelatorioService relatorioService;
    private final PacienteRepository pacienteRepository;

    public PacienteService(RelatorioService relatorioService,
                           PacienteRepository pacienteRepository) {

        this.relatorioService = relatorioService;
        this.pacienteRepository = pacienteRepository;
    }

    public int importarPacientes(String caminhoRelatorio) {

        var pacientes = relatorioService.lerRelatorio(caminhoRelatorio);

        int quantidadeImportada = 0;

        for (PacienteDomain paciente : pacientes) {

            if (!pacienteRepository.existsById(paciente.getIdPaciente())) {

                var pacienteEntity = converterParaEntity(paciente);

                pacienteRepository.insert(pacienteEntity);

                quantidadeImportada++;
            }
        }

        return quantidadeImportada;
    }

    private PacienteEntity converterParaEntity(PacienteDomain paciente) {

        var entity = new PacienteEntity();

        entity.setIdPaciente(paciente.getIdPaciente());
        entity.setNomeCompleto(paciente.getNomeCompleto());
        entity.setDataNascimento(paciente.getDataNascimento());
        entity.setTelefone(paciente.getTelefone());
        entity.setEmail(paciente.getEmail());
        entity.setCidade(paciente.getCidade());
        entity.setEstado(paciente.getEstado());
        entity.setSituacao(paciente.getSituacao());
        entity.setDataCadastro(paciente.getDataCadastro());
        entity.setIdUsuarioCadastro(paciente.getIdUsuarioCadastro());

        return entity;
    }

    public List<PacienteRespostaDto> listarPacientes() {

        return pacienteRepository.findAll()
                .stream()
                .map(this::converterParaDto)
                .toList();
    }

    private PacienteRespostaDto converterParaDto(PacienteEntity paciente) {

        return new PacienteRespostaDto(
                paciente.getIdPaciente(),
                paciente.getNomeCompleto(),
                paciente.getDataNascimento(),
                paciente.getTelefone(),
                paciente.getEmail(),
                paciente.getCidade(),
                paciente.getEstado(),
                paciente.getSituacao()
        );
    }

    public PacienteRespostaDto buscarPacientePorId(String idPaciente) {

        var paciente = pacienteRepository.findById(idPaciente)
                .orElseThrow(() -> new PacienteNaoEncontradoException(
                        "Paciente não encontrado com o ID: " + idPaciente
                ));

        return converterParaDto(paciente);
    }
}