package com.project.agendamento_medico.controller;


import com.project.agendamento_medico.entity.Medico;
import com.project.agendamento_medico.entity.Paciente;
import com.project.agendamento_medico.service.MedicoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/medicos")
@RequiredArgsConstructor
public class MedicoController {

    private final MedicoService service;

    @PostMapping
    public Medico salvar(@RequestBody Medico medico){
        return service.salvar(medico);
    }

    @GetMapping
    public List<Medico> listar(){
        return service.listar();
    }

    @GetMapping("/{id}")
    public  Medico buscar(@PathVariable Long id){
        return service.buscarPorId(id);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id){
        service.deletar(id);
    }

}
