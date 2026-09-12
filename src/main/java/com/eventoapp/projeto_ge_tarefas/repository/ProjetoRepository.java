package com.eventoapp.projeto_ge_tarefas.repository;
import com.eventoapp.projeto_ge_tarefas.domain.Projeto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProjetoRepository extends JpaRepository<Projeto, Long> {
}