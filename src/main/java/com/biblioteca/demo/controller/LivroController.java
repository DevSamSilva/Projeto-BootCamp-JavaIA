package com.biblioteca.demo.controller;

import com.biblioteca.demo.model.Livro;
import com.biblioteca.demo.service.LivroService;
import com.biblioteca.demo.service.UsuarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/livros")
public class LivroController {

    private LivroService livroService;
    public LivroController(LivroService livroService){
        this.livroService = livroService;
    }

    @PostMapping
    public ResponseEntity<Livro> inserir(@RequestBody Livro livro){
        livro = livroService.inserir(livro);
        return ResponseEntity.ok().body(livro);
    }

    @GetMapping
    public ResponseEntity<List<Livro>> findAll(){
        List<Livro> list = livroService.findAll();
        return ResponseEntity.ok().body(list);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<Livro> findById(@PathVariable Long id){
        Livro obj = livroService.findById(id);
        return ResponseEntity.ok().body(obj);
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        livroService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<Livro> update(@PathVariable Long id, @RequestBody Livro obj){
        obj = livroService.update(id,obj);
        return ResponseEntity.ok().body(obj);
    }

}
