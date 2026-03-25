package com.project.agendamento_medico.controller;


import com.project.agendamento_medico.dto.ConsultaRequestDTO;
import com.project.agendamento_medico.entity.Consulta;
import com.project.agendamento_medico.service.ConsultaService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/consultas")
@RequiredArgsConstructor
public class ConsultaController {

    private final ConsultaService service;

    @PostMapping
    public Consulta agendar(@RequestBody ConsultaRequestDTO dto){
        return service.agendar(dto);
    }
}
