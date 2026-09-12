package com.eventoapp.projeto_ge_tarefas.service;

import com.eventoapp.projeto_ge_tarefas.domain.Responsavel;
import com.eventoapp.projeto_ge_tarefas.repository.ResponsavelRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ResponsavelService {

    private final ResponsavelRepository responsavelRepository;

    public ResponsavelService(ResponsavelRepository responsavelRepository) {
        this.responsavelRepository = responsavelRepository;
    }

    public Responsavel cadastrar(String nome, String email) {
        Responsavel responsavel = new Responsavel(nome, email);
        return responsavelRepository.save(responsavel);
    }

    public List<Responsavel> listar() {
        return responsavelRepository.findAll();
    }
}
