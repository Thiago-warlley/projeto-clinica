package com.br.clinico.mapper;


import com.br.clinico.dto.CadastroPacienteRequest;
import com.br.clinico.entity.CadastroPacienteEntity;

public class CadastroPacienteMapper {
    public static CadastroPacienteEntity toEntity(CadastroPacienteRequest request) {
      CadastroPacienteEntity entity = new CadastroPacienteEntity();
      entity.setNome(request.nome());
        entity.setCpf(request.cpf());
        entity.setTelefone(request.telefone());
        entity.setEmail(request.email());
        entity.setEndereco(request.endereco());
        entity.setSexo(request.sexo());
        entity.setDataNascimento(request.dataNascimento());
        return entity;
    }
}
