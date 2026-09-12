package com.eventoapp.projeto_ge_tarefas.controller;
import com.eventoapp.projeto_ge_tarefas.domain.Projeto;
import com.eventoapp.projeto_ge_tarefas.service.ProjetoService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/projetos")
public class ProjetoController {

    private final ProjetoService projetoService;

    public ProjetoController(ProjetoService projetoService) {
        this.projetoService = projetoService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Projeto cadastrar(@RequestBody Projeto projeto) {
        return projetoService.cadastrar(projeto.getNome(), projeto.getDescricao());
    }

    @GetMapping
    public List<Projeto> listar() {
        return projetoService.listar();
    }
}