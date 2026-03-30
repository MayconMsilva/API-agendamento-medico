package com.project.agendamento_medico.service;

import com.project.agendamento_medico.entity.Paciente;
import com.project.agendamento_medico.exception.ResourceNotFoundException;
import com.project.agendamento_medico.repository.PacienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PacienteService {

    private final PacienteRepository repository;


    public Paciente salvar(Paciente paciente){
        return repository.save(paciente);
    }


    public List<Paciente> listar(){
        return repository.findAll();
    }

    public Paciente buscarPorId(Long id){
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Paciente Não Encontrado"));
    }


    public void deletar(Long id){
        repository.deleteById(id);
    }


}
