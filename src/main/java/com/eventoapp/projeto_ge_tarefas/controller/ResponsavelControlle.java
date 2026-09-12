package com.eventoapp.projeto_ge_tarefas.controller;



import com.eventoapp.projeto_ge_tarefas.domain.Responsavel;
import com.eventoapp.projeto_ge_tarefas.service.ResponsavelService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/responsaveis")
class ResponsavelController {

    private final ResponsavelService responsavelService;

    public ResponsavelController(ResponsavelService responsavelService) {
        this.responsavelService = responsavelService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Responsavel cadastrar(@RequestBody Responsavel responsavel) {
        return responsavelService.cadastrar(responsavel.getNome(), responsavel.getEmail());
    }

    @GetMapping
    public List<Responsavel> listar() {
        return responsavelService.listar();
    }
}