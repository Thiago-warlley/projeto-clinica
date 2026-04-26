package com.br.clinico.entity;

import java.time.LocalDate;
import java.util.UUID;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity(name = "cadastro_paciente")
@Table(name = "cadastro_paciente")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CadastroPacienteEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private String nome;
    private String cpf;
    private String telefone;
    private String email;
    private String endereco;
    private String sexo;
    private LocalDate dataNascimento;
    
}
