package com.project.agendamento_medico.dto;


import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ConsultaRequestDTO {

    private LocalDateTime data;
    private Long pacienteId;
    private Long medicoId;
}
