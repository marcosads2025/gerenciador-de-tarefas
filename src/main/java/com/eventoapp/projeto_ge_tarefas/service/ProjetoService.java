package com.eventoapp.projeto_ge_tarefas.service;


import com.eventoapp.projeto_ge_tarefas.domain.Projeto;
import com.eventoapp.projeto_ge_tarefas.repository.ProjetoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProjetoService {

    private final ProjetoRepository projetoRepository;

    public ProjetoService(ProjetoRepository projetoRepository) {
        this.projetoRepository = projetoRepository;
    }

    public Projeto cadastrar(String nome, String descricao) {
        Projeto projeto = new Projeto(nome, descricao);
        return projetoRepository.save(projeto);
    }

    public List<Projeto> listar() {
        return projetoRepository.findAll();
    }
}