package com.lucastm.projetoteste;

import java.util.List;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/livros")
public class LivroController {

    private final LivroService service;

    public LivroController(LivroService service) {
        this.service = service;
    }

    @GetMapping
    public List<Livro> listarTodos(){
        return service.ListarTodos();
    }

    @PostMapping
    public Livro cadastrar(@RequestBody Livro livro){
        return service.salvar(livro);
    }
}
