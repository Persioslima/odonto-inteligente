package com.odonto.inteligente.service;

import com.odonto.inteligente.domain.PacienteDomain;
import com.odonto.inteligente.entity.PacienteEntity;
import com.odonto.inteligente.repository.PacienteRepository;
import org.springframework.stereotype.Service;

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
}