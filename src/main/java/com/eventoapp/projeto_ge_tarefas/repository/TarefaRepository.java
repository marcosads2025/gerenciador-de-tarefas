package com.eventoapp.projeto_ge_tarefas.repository;
import com.eventoapp.projeto_ge_tarefas.domain.StatusTarefa;
import com.eventoapp.projeto_ge_tarefas.domain.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TarefaRepository extends JpaRepository<Tarefa, Long> {


    List<Tarefa> findByStatus(StatusTarefa status);

    List<Tarefa> findByProjetoId(Long projetoId);
}
