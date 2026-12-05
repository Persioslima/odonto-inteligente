package com.odonto.inteligente.service;

import com.odonto.inteligente.domain.PacienteDomain;
import com.odonto.inteligente.dto.AtualizarPacienteDto;
import com.odonto.inteligente.dto.CriarPacienteDto;
import com.odonto.inteligente.dto.PacienteRespostaDto;
import com.odonto.inteligente.entity.PacienteEntity;
import com.odonto.inteligente.exception.PacienteNaoEncontradoException;
import com.odonto.inteligente.repository.PacienteRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PacienteService {

    private final RelatorioService relatorioService;
    private final PacienteRepository pacienteRepository;
    private final SequenciaService sequenciaService;

    public PacienteService(RelatorioService relatorioService,
                           PacienteRepository pacienteRepository,
                           SequenciaService sequenciaService) {

        this.relatorioService = relatorioService;
        this.pacienteRepository = pacienteRepository;
        this.sequenciaService = sequenciaService;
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

    private void sincronizarSequenciaPacientes() {

        var maiorNumero = pacienteRepository.findAll()
                .stream()
                .map(PacienteEntity::getIdPaciente)
                .filter(id-> id != null && id.matches("PAC[0-9]+"))
                .mapToLong(id-> Long.parseLong(id.substring(3)))
                .max()
                .orElse(0L);

        sequenciaService.sincronizarSequencia("pacientes", maiorNumero);
    }

    private String gerarIdPaciente() {

        sincronizarSequenciaPacientes();

        var numero = sequenciaService.gerarSequencia("pacientes");

        return String.format("PAC%03d", numero);
    }

    public PacienteRespostaDto criarPaciente(CriarPacienteDto dto) {

        var paciente = new PacienteEntity();

        paciente.setIdPaciente(gerarIdPaciente());
        paciente.setNomeCompleto(dto.nomeCompleto());
        paciente.setDataNascimento(dto.dataNascimento());
        paciente.setTelefone(dto.telefone());
        paciente.setEmail(dto.email());
        paciente.setCidade(dto.cidade());
        paciente.setEstado(dto.estado());
        paciente.setSituacao("ATIVO");
        paciente.setDataCadastro(LocalDateTime.now());
        paciente.setIdUsuarioCadastro("SISTEMA");

        var pacienteSalvo = pacienteRepository.insert(paciente);

        return converterParaDto(pacienteSalvo);
    }

    public PacienteRespostaDto atualizarPaciente(
            String idPaciente,
            AtualizarPacienteDto dto) {
         var paciente = pacienteRepository.findById(idPaciente)
                 .orElseThrow(()->new PacienteNaoEncontradoException(
                         "Paciente não encontrado com id"));

        paciente.setNomeCompleto(dto.nomeCompleto());
        paciente.setDataNascimento(dto.dataNascimento());
        paciente.setTelefone(dto.telefone());
        paciente.setEmail(dto.email());
        paciente.setCidade(dto.cidade());
        paciente.setEstado(dto.estado());

        var pacienteAtualizado = pacienteRepository.save(paciente);

        return converterParaDto(pacienteAtualizado);
    }

    public PacienteRespostaDto inativarPaciente( String idPaciente) {

        var paciente = pacienteRepository.findById(idPaciente)
                .orElseThrow(()->new PacienteNaoEncontradoException(
                        "Paciente não encontrado com ID: "+ idPaciente));

        if ("INATIVO".equals(paciente.getSituacao())) {

            return converterParaDto(paciente);
        }

        paciente.setSituacao("INATIVO");

        var pacienteInativado = pacienteRepository.save(paciente);

        return converterParaDto(pacienteInativado);
    }

    public PacienteRespostaDto retivarPaciente(String idPaciente) {

        var paciente = pacienteRepository.findById(idPaciente)
                .orElseThrow(()->new PacienteNaoEncontradoException(
                        "Paciente não encontrado com ID: "+ idPaciente));

        if ("ATIVO".equals(paciente.getSituacao())) {

            converterParaDto(paciente);
        }

        paciente.setSituacao("ATIVO");

        var pacienteReativado = pacienteRepository.save(paciente);

        return converterParaDto(pacienteReativado);
    }
}