package com.project.agendamento_medico.repository;

import com.project.agendamento_medico.entity.Consulta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConsultaRepository extends JpaRepository<Consulta, Long> {
}
