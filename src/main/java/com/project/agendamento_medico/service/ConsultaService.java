package com.project.agendamento_medico.service;


import com.project.agendamento_medico.dto.ConsultaRequestDTO;
import com.project.agendamento_medico.entity.Consulta;
import com.project.agendamento_medico.entity.Medico;
import com.project.agendamento_medico.entity.Paciente;
import com.project.agendamento_medico.repository.ConsultaRepository;
import com.project.agendamento_medico.repository.MedicoRepository;
import com.project.agendamento_medico.repository.PacienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

@Service
@RequiredArgsConstructor
public class ConsultaService {

    private final ConsultaRepository consultaRepository;
    private final PacienteRepository pacienteRepository;
    private final MedicoRepository medicoRepository;


    public Consulta agendar(ConsultaRequestDTO dto){
        Paciente paciente = pacienteRepository.findById(dto.getPacienteId())
                .orElseThrow(() -> new RuntimeException("Paciente Não Encontrado"));


        Medico medico = medicoRepository.findById(dto.getMedicoId())
                .orElseThrow(()-> new RuntimeException("Medico Não Encontrado"));


        Consulta consulta = new Consulta();
        consulta.setData(dto.getData());
        consulta.setPaciente(paciente);
        consulta.setMedico(medico);

        return consultaRepository.save(consulta);
    }
}
