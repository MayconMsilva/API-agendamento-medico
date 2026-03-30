package com.project.agendamento_medico.controller;


import com.project.agendamento_medico.entity.Consulta;
import com.project.agendamento_medico.entity.Medico;
import com.project.agendamento_medico.entity.Paciente;
import com.project.agendamento_medico.service.MedicoService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/medicos")
@RequiredArgsConstructor
public class MedicoController {

    private final MedicoService service;

    @Operation(summary = "Cadastrar Médico")
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public Medico salvar(@RequestBody Medico medico){
        return service.salvar(medico);
    }

    @Operation(summary = "Listar Médicos")
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public List<Medico> listar(){
        return service.listar();
    }

    @Operation(summary = "Buscar Médicos")
    @GetMapping("/{id}")
    public  Medico buscar(@PathVariable Long id){
        return service.buscarPorId(id);
    }

    @Operation(summary = "Deletar Médicos")
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id){
        service.deletar(id);
    }



}
