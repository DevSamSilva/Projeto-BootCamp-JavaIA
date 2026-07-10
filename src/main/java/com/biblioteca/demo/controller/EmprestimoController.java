package com.biblioteca.demo.controller;

import com.biblioteca.demo.model.Emprestimo;
import com.biblioteca.demo.model.Livro;
import com.biblioteca.demo.service.EmprestimoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/emprestimos")
public class EmprestimoController {

    private EmprestimoService emprestimoService;

    public EmprestimoController(EmprestimoService emprestimoService) {
        this.emprestimoService = emprestimoService;
    }

    @PostMapping
    public ResponseEntity<Emprestimo> inserir(@RequestBody Emprestimo emprestimo) {
        emprestimo = emprestimoService.inserir(emprestimo);
        return ResponseEntity.ok().body(emprestimo);
    }

    @GetMapping
    public ResponseEntity<List<Emprestimo>> findAll() {
        List<Emprestimo> list = emprestimoService.findAll();
        return ResponseEntity.ok().body(list);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<Emprestimo> findById(@PathVariable Long id) {
        Emprestimo obj = emprestimoService.findById(id);
        return ResponseEntity.ok().body(obj);
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        emprestimoService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<Emprestimo> update(@PathVariable Long id, @RequestBody Emprestimo obj) {
        obj = emprestimoService.update(id, obj);
        return ResponseEntity.ok().body(obj);
    }

    @PostMapping(value = "/realizar")
    public ResponseEntity<Emprestimo> realizarEmprestimo(@RequestParam Long usuarioId, @RequestParam Long livroId) {
        Emprestimo obj = emprestimoService.realizarEmprestimo(usuarioId, livroId);
        return ResponseEntity.ok().body(obj);
    }

}
