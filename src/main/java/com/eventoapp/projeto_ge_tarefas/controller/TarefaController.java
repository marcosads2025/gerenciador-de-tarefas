package com.eventoapp.projeto_ge_tarefas.controller;


import com.eventoapp.projeto_ge_tarefas.domain.Prioridade;
import com.eventoapp.projeto_ge_tarefas.domain.StatusTarefa;
import com.eventoapp.projeto_ge_tarefas.domain.Tarefa;
import com.eventoapp.projeto_ge_tarefas.service.TarefaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import java.net.URI;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/tarefas")
public class TarefaController {

    private final TarefaService tarefaService;

    public TarefaController(TarefaService tarefaService) {
        this.tarefaService = tarefaService;
    }

    @PostMapping
    public ResponseEntity<Tarefa> criar(@RequestBody Map<String, Object> dados) {
        String titulo = (String) dados.get("titulo");
        String descricao = (String) dados.get("descricao");
        Prioridade prioridade = Prioridade.valueOf((String) dados.get("prioridade"));
        LocalDate prazo = dados.get("prazo") != null ? LocalDate.parse((String) dados.get("prazo")) : null;

        Long projetoId = ((Number) ((Map<?, ?>) dados.get("projeto")).get("id")).longValue();
        Long responsavelId = dados.get("responsavel") != null
                ? ((Number) ((Map<?, ?>) dados.get("responsavel")).get("id")).longValue()
                : null;

        Tarefa criada = tarefaService.criar(titulo, descricao, prioridade, prazo, projetoId, responsavelId);

        URI localizacao = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(criada.getId())
                .toUri();

        return ResponseEntity.created(localizacao).body(criada);
    }

    @GetMapping
    public List<Tarefa> listar(
            @RequestParam(required = false) StatusTarefa status,
            @RequestParam(required = false) Long projetoId) {
        return tarefaService.listar(status, projetoId);
    }

    @GetMapping("/{id}")
    public Tarefa buscar(@PathVariable Long id) {
        return tarefaService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public Tarefa atualizar(@PathVariable Long id, @RequestBody Map<String, Object> dados) {
        String titulo = (String) dados.get("titulo");
        String descricao = (String) dados.get("descricao");
        StatusTarefa status = dados.get("status") != null
                ? StatusTarefa.valueOf((String) dados.get("status"))
                : null;
        Prioridade prioridade = dados.get("prioridade") != null
                ? Prioridade.valueOf((String) dados.get("prioridade"))
                : null;
        LocalDate prazo = dados.get("prazo") != null ? LocalDate.parse((String) dados.get("prazo")) : null;
        Long responsavelId = dados.get("responsavel") != null
                ? ((Number) ((Map<?, ?>) dados.get("responsavel")).get("id")).longValue()
                : null;

        return tarefaService.atualizar(id, titulo, descricao, status, prioridade, prazo, responsavelId);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void remover(@PathVariable Long id) {
        tarefaService.remover(id);
    }
}