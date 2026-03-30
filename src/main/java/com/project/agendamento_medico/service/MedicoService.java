package com.project.agendamento_medico.service;

import com.project.agendamento_medico.entity.Medico;
import com.project.agendamento_medico.entity.Paciente;
import com.project.agendamento_medico.exception.ResourceNotFoundException;
import com.project.agendamento_medico.repository.MedicoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MedicoService {


    private final MedicoRepository  repository;


    public Medico salvar(Medico medico){
        return repository.save(medico);
    }


    public List<Medico> listar(){
        return repository.findAll();
    }

    public Medico buscarPorId(Long id){
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Médico Não Encontrado"));
    }


    public void deletar(Long id){
        repository.deleteById(id);
    }
}
