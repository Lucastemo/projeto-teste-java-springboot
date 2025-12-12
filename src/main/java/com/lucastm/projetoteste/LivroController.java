package com.lucastm.projetoteste;

import java.util.List;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/livros")
public class LivroController {

    private final LivroRepository repository;

    public LivroController(LivroRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Livro> listarTodos(){
        return repository.findAll();
    }

    @PostMapping
    public Livro cadastrar(@RequestBody Livro livro){
        return repository.save(livro);
    }
}
