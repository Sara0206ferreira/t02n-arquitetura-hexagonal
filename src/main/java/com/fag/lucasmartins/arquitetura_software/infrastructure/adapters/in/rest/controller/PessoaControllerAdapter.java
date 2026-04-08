package com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.rest.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fag.lucasmartins.arquitetura_software.application.services.PessoaService;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.rest.dto.PessoaDTO;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.rest.mapper.PessoaMapper;

@RestController
@RequestMapping("/pessoas")
public class PessoaControllerAdapter {
    private final PessoaService service;

    public PessoaControllerAdapter(PessoaService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Object> criar(@RequestBody PessoaDTO dto) {
        try {
            var bo = PessoaMapper.toBO(dto);
            return ResponseEntity.status(201).body(service.criarPessoa(bo));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}