package com.biblioteca.demo.service;

import com.biblioteca.demo.exception.DatabaseException;
import com.biblioteca.demo.exception.ResouceNotFoundException;
import com.biblioteca.demo.model.Livro;
import com.biblioteca.demo.repository.LivroRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LivroService {


    private LivroRepository livroRepository;

    public LivroService(LivroRepository livroRepository) {
        this.livroRepository = livroRepository;
    }

    public Livro inserir(Livro livro) {
        return livroRepository.save(livro);
    }

    public List<Livro> findAll() {
        return livroRepository.findAll();
    }

    public Livro findById(Long id) {
        Optional<Livro> livro = livroRepository.findById(id);
        return livro.orElseThrow(() -> new ResouceNotFoundException(id));
    }

    public void delete(Long id) {
        try {
            livroRepository.deleteById(id);
        } catch (EmptyResultDataAccessException e) {
            throw new ResouceNotFoundException(id);
        } catch (EntityNotFoundException e) {
            throw new DatabaseException(e.getMessage());
        }
    }

    public Livro update(Long id, Livro livro){
        try{
            Livro obj = livroRepository.getReferenceById(id);
            updateData(obj,livro);
            return livroRepository.save(obj);
        } catch (EntityNotFoundException e){
            throw  new ResouceNotFoundException(id);
        }
    }

    public void updateData(Livro livro, Livro obj){
        livro.setAutor(obj.getAutor());
        livro.setIsbn(obj.getIsbn());
        livro.setTitulo(obj.getTitulo());
        livro.setQuantidadeDisponivel(obj.getQuantidadeDisponivel());
    }
}
