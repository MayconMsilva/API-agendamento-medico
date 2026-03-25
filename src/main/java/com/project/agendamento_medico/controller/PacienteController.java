package com.project.agendamento_medico.controller;


import com.project.agendamento_medico.entity.Paciente;
import com.project.agendamento_medico.service.PacienteService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pacientes")
@RequiredArgsConstructor
public class PacienteController {


    private final PacienteService service;


    @PostMapping
    public Paciente salvar(@RequestBody Paciente paciente){
        return service.salvar(paciente);
    }

    @GetMapping
    public List<Paciente> listar(){
        return service.listar();
    }

    @GetMapping("/{id}")
    public  Paciente buscar(@PathVariable Long id){
        return service.buscarPorId(id);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id){
        service.deletar(id);
    }
}
