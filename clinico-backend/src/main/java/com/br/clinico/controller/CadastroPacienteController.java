package com.br.clinico.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.br.clinico.dto.CadastroPacienteRequest;
import com.br.clinico.entity.CadastroPacienteEntity;
import com.br.clinico.service.CadastroPacienteService;

@RestController
@RequestMapping("/cadastro")
public class CadastroPacienteController {

    private CadastroPacienteService service;

   
  @GetMapping("/paciente")
    public String cadastrarPaciente() {
    return "Teste";
  }

  @PostMapping
  public CadastroPacienteEntity cadastrat (@RequestBody CadastroPacienteRequest request) {

    return service.cadastrar(request);
  }
    
}
