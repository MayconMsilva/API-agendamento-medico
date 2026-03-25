package com.project.agendamento_medico.entity;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "medicos")
public class Medico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    private String especialidade;
}
