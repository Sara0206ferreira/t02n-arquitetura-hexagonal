package com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.rest.mapper;

import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PessoaBO;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.rest.dto.PessoaDTO;

public class PessoaMapper {
    public static PessoaBO toBO(PessoaDTO dto) {
        return new PessoaBO(dto.getId(), dto.getNomeCompleto(), dto.getCpf(), 
                           dto.getDataNascimento(), dto.getEmail(), dto.getTelefone());
    }
}