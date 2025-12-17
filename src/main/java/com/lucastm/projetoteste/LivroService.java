package com.lucastm.projetoteste;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LivroService {

    private final LivroRepository repository;

    public LivroService(LivroRepository repository){
        this.repository = repository;
    }

    public List<Livro> ListarTodos(){
        return repository.findAll();
    }

    public Livro buscarPorId(Long id){
        return repository.findById(id)
                .orElseThrow(() -> new LivroNaoEncontradoException("Livro não encontrado!"));
    }

    public List<Livro> buscarPorAno(Integer ano){
        return ano != null ? repository.findByAnoPublicacao(ano) : repository.findAll();
    }

    public Livro salvar(Livro livro){
        if (repository.existsByTitulo(livro.getTitulo())) {
            throw new LivroDuplicadoException("Um livro com este título já foi cadastrado!");
        }
        return repository.save(livro);
    }

    public void deletar(Long id){
        if(!repository.existsById(id)){
            throw new LivroNaoEncontradoException("Livro não encontrado!");
        }
        repository.deleteById(id);
    }

    public Livro atualizar(Long id, Livro livro){
        Livro livroEncontrado = repository.findById(id)
                .orElseThrow(() -> new LivroNaoEncontradoException("Livro não encontrado!"));
        livroEncontrado.setTitulo(livro.getTitulo() != null ? livro.getTitulo() : livroEncontrado.getTitulo());
        livroEncontrado.setAutor(livro.getAutor() != null ? livro.getAutor() : livroEncontrado.getAutor());
        livroEncontrado.setAnoPublicacao(livro.getAnoPublicacao() != null ? livro.getAnoPublicacao() : livroEncontrado.getAnoPublicacao());
        return repository.save(livroEncontrado);
    }
}
