package com.odonto.inteligente.controller;

import com.odonto.inteligente.dto.AtualizarPacienteDto;
import com.odonto.inteligente.dto.CriarPacienteDto;
import com.odonto.inteligente.dto.PacienteRespostaDto;
import com.odonto.inteligente.service.PacienteService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/pacientes")
public class PacienteController {

    private final PacienteService pacienteService;

    public PacienteController(PacienteService pacienteService) {
        this.pacienteService = pacienteService;
    }

    @PostMapping("/importar")
    public ResponseEntity<Integer> importarPacientes() {

        var quantidadeImportada = pacienteService.importarPacientes(
                "relatorios/pacientes.csv");

        return ResponseEntity.ok(quantidadeImportada);
    }

    @GetMapping
    public ResponseEntity<List<PacienteRespostaDto>> listarPacientes() {

        var pacientes = pacienteService.listarPacientes();

        return ResponseEntity.ok(pacientes);
    }

    @GetMapping("/{idPaciente}")
    public ResponseEntity<PacienteRespostaDto> buscarPacientePorId(
            @PathVariable String idPaciente) {

        var paciente = pacienteService.buscarPacientePorId(idPaciente);

        return ResponseEntity.ok(paciente);
    }

    @PostMapping
    public ResponseEntity<PacienteRespostaDto> criarPaciente(
            @RequestBody @Valid CriarPacienteDto dto) {

        var paciente = pacienteService.criarPaciente(dto);

        return ResponseEntity
                .created(URI.create("/pacientes/"+ paciente.idPaciente()))
                .body(paciente);
    }

    @PutMapping("/{idPaciente}")
    public ResponseEntity<PacienteRespostaDto> atualizarPaciente(
            @PathVariable String idPaciente,
            @RequestBody @Valid AtualizarPacienteDto dto) {

        var paciente = pacienteService.atualizarPaciente(idPaciente, dto);

        return ResponseEntity.ok(paciente);
    }

    @PatchMapping("/{idPaciente}/inativar")
    public ResponseEntity<PacienteRespostaDto> inativarPaciente(
            @PathVariable String idPaciente) {

        var paciente = pacienteService.inativarPaciente(idPaciente);

        return ResponseEntity.ok(paciente);
    }

    @PatchMapping("/{idPaciente}/reativar")
    public ResponseEntity<PacienteRespostaDto> reativarPaciente(
            @PathVariable String idPaciente) {

        var paciente = pacienteService.reativarPaciente(idPaciente);

        return ResponseEntity.ok(paciente);
    }
}