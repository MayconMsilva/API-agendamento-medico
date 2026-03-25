package com.project.agendamento_medico.repository;

import com.project.agendamento_medico.entity.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PacienteRepository extends JpaRepository<Paciente, Long> {
}
