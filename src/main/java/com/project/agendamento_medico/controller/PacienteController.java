package com.project.agendamento_medico.controller;


import com.project.agendamento_medico.entity.Paciente;
import com.project.agendamento_medico.service.PacienteService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pacientes")
@RequiredArgsConstructor
public class PacienteController {


    private final PacienteService service;


    @Operation(summary = "Cadastrar Paciente")
    @PostMapping
    public Paciente salvar(@RequestBody Paciente paciente){
        return service.salvar(paciente);
    }

    @Operation(summary = "Listar Pacientes")
    @GetMapping
    public List<Paciente> listar(){
        return service.listar();
    }

    @Operation(summary = "Buscar Paciente por Id")
    @GetMapping("/{id}")
    public  Paciente buscar(@PathVariable Long id){
        return service.buscarPorId(id);
    }

    @Operation(summary = "Deletar Pacientes")
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id){
        service.deletar(id);
    }
}
