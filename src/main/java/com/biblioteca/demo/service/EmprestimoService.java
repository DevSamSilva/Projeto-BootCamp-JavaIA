package com.biblioteca.demo.service;

import com.biblioteca.demo.Status;
import com.biblioteca.demo.exception.DatabaseException;
import com.biblioteca.demo.exception.ResouceNotFoundException;
import com.biblioteca.demo.model.Emprestimo;
import com.biblioteca.demo.model.Livro;
import com.biblioteca.demo.model.Usuario;
import com.biblioteca.demo.repository.EmprestimoRepository;
import com.biblioteca.demo.repository.LivroRepository;
import com.biblioteca.demo.repository.UsuarioRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class EmprestimoService {

    private LivroRepository livroRepository;
    private UsuarioRepository usuarioRepository;
    private EmprestimoRepository emprestimoRepository;

    public EmprestimoService(LivroRepository livroRepository, UsuarioRepository usuarioRepository, EmprestimoRepository emprestimoRepository) {
        this.livroRepository = livroRepository;
        this.usuarioRepository = usuarioRepository;
        this.emprestimoRepository = emprestimoRepository;

    }

    public Emprestimo inserir(Emprestimo emprestimo) {
        return emprestimoRepository.save(emprestimo);
    }

    public List<Emprestimo> findAll() {
        return emprestimoRepository.findAll();
    }

    public Emprestimo findById(Long id) {
        Optional<Emprestimo> emprestimo = emprestimoRepository.findById(id);
        return emprestimo.orElseThrow(() -> new ResouceNotFoundException(id));
    }

    public void delete(Long id) {
        try {
            emprestimoRepository.deleteById(id);
        } catch (EmptyResultDataAccessException e) {
            throw new ResouceNotFoundException(id);
        } catch (EntityNotFoundException e) {
            throw new DatabaseException(e.getMessage());
        }
    }

    public Emprestimo update(Long id, Emprestimo emprestimo) {
        try {
            Emprestimo obj = emprestimoRepository.getReferenceById(id);
            updateData(obj, emprestimo);
            return emprestimoRepository.save(obj);
        } catch (EntityNotFoundException e) {
            throw new ResouceNotFoundException(id);
        }
    }

    public void updateData(Emprestimo emprestimo, Emprestimo obj) {
        emprestimo.setDataEmprestimo(obj.getDataEmprestimo());
        emprestimo.setDataDevolucao(obj.getDataDevolucao());
        emprestimo.setStatus(obj.getStatus());
        emprestimo.setDataPrevistaDevolucao(obj.getDataPrevistaDevolucao());
        emprestimo.setUsuario(obj.getUsuario());
        emprestimo.setLivro(obj.getLivro());
    }

    @Transactional
    public Emprestimo realizarEmprestimo(Long usuarioId, Long livroId) {
        Livro livro = livroRepository.findById(livroId).orElseThrow(() -> new ResouceNotFoundException(livroId));
        Usuario usuario = usuarioRepository.findById(usuarioId).orElseThrow(() -> new ResouceNotFoundException(usuarioId));

        if (livro.getQuantidadeDisponivel() <= 0) {
            throw new DatabaseException("Livro indisponivel");
        }

        Emprestimo emprestimo = new Emprestimo();
        emprestimo.setLivro(livro);
        emprestimo.setUsuario(usuario);
        emprestimo.setDataEmprestimo(LocalDateTime.now());
        emprestimo.setDataPrevistaDevolucao(LocalDateTime.now().plusDays(7));
        emprestimo.setDataDevolucao(null);
        emprestimo.setStatus(Status.ATIVO);

        livro.setQuantidadeDisponivel(livro.getQuantidadeDisponivel() - 1);

        emprestimoRepository.save(emprestimo);

        return emprestimo;
    }

}
