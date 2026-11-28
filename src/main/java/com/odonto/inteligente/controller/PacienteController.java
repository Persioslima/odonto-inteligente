package com.odonto.inteligente.controller;

import com.odonto.inteligente.service.PacienteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
}