package com.eventoapp.projeto_ge_tarefas.service;



import com.eventoapp.projeto_ge_tarefas.domain.*;
import com.eventoapp.projeto_ge_tarefas.repository.ProjetoRepository;
import com.eventoapp.projeto_ge_tarefas.repository.ResponsavelRepository;
import com.eventoapp.projeto_ge_tarefas.repository.TarefaRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class TarefaService {

    private final TarefaRepository tarefaRepository;
    private final ProjetoRepository projetoRepository;
    private final ResponsavelRepository responsavelRepository;

    public TarefaService(TarefaRepository tarefaRepository,
                         ProjetoRepository projetoRepository,
                         ResponsavelRepository responsavelRepository) {
        this.tarefaRepository = tarefaRepository;
        this.projetoRepository = projetoRepository;
        this.responsavelRepository = responsavelRepository;
    }

    public Tarefa criar(String titulo, String descricao, Prioridade prioridade,
                        LocalDate prazo, Long projetoId, Long responsavelId) {

        Projeto projeto = projetoRepository.findById(projetoId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Projeto não encontrado: " + projetoId));

        Responsavel responsavel = null;
        if (responsavelId != null) {
            responsavel = responsavelRepository.findById(responsavelId).orElse(null);
        }

        Tarefa tarefa = new Tarefa(titulo, descricao, prioridade, prazo, projeto, responsavel);
        return tarefaRepository.save(tarefa);
    }

    public List<Tarefa> listar(StatusTarefa status, Long projetoId) {
        if (status != null) {
            return tarefaRepository.findByStatus(status);
        }
        if (projetoId != null) {
            return tarefaRepository.findByProjetoId(projetoId);
        }
        return tarefaRepository.findAll();
    }

    public Tarefa buscarPorId(Long id) {
        return tarefaRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Tarefa não encontrada: " + id));
    }

    public Tarefa atualizar(Long id, String titulo, String descricao, StatusTarefa status,
                            Prioridade prioridade, LocalDate prazo, Long responsavelId) {

        Tarefa tarefa = buscarPorId(id);

        tarefa.setTitulo(titulo);
        tarefa.setDescricao(descricao);
        tarefa.setPrioridade(prioridade);
        tarefa.setPrazo(prazo);


        if (status == StatusTarefa.CONCLUIDA && tarefa.getConcluidaEm() == null) {
            tarefa.setStatus(StatusTarefa.CONCLUIDA);
        } else if (status != null) {
            tarefa.setStatus(status);
        }

        if (responsavelId != null) {
            Responsavel resp = responsavelRepository.findById(responsavelId).orElse(null);
            tarefa.setResponsavel(resp);
        }

        return tarefaRepository.save(tarefa);
    }

    public void remover(Long id) {
        Tarefa tarefa = buscarPorId(id);
        tarefaRepository.delete(tarefa);
    }
}