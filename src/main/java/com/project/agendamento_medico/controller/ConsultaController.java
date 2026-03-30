package com.project.agendamento_medico.controller;


import com.project.agendamento_medico.dto.ConsultaRequestDTO;
import com.project.agendamento_medico.entity.Consulta;
import com.project.agendamento_medico.service.ConsultaService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/consultas")
@RequiredArgsConstructor
public class ConsultaController {

    private final ConsultaService service;

    @Operation(summary = "Agendar Consultas")
    @PreAuthorize("hasAnyRole('ADMIN', 'MEDICO')")
    @PostMapping
    public Consulta agendar(@RequestBody ConsultaRequestDTO dto){
        return service.agendar(dto);
    }

    @Operation(summary = "Listar Consultas")
    @PreAuthorize("hasAnyRole('ADMIN', 'MEDICO')")
    @GetMapping
    public List<Consulta> listar(){
        return service.listar();
    }
}
