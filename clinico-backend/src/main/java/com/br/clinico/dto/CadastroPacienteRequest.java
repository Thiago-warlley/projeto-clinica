package com.br.clinico.dto;

import java.time.LocalDate;

public record CadastroPacienteRequest(

    // AQUI FICAM OS DADOS QUE O ANGULAR VAI ENVIAR PARA O BACKEND PARA CADASTRAR UM PACIENTE   
    String nome,
    String cpf,
    String telefone,
    String email,
    String endereco,
    String sexo,
    LocalDate dataNascimento
    
) {
    
}
