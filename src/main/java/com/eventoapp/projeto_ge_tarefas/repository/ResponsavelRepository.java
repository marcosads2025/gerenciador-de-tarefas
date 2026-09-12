package com.eventoapp.projeto_ge_tarefas.repository;

import com.eventoapp.projeto_ge_tarefas.domain.Responsavel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ResponsavelRepository extends JpaRepository<Responsavel, Long> {
}