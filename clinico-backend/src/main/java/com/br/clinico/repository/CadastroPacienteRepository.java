package com.br.clinico.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.br.clinico.entity.CadastroPacienteEntity;

public interface CadastroPacienteRepository extends JpaRepository<CadastroPacienteEntity, UUID> {
    
}
