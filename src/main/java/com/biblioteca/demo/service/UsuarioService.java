package com.biblioteca.demo.service;

import com.biblioteca.demo.exception.DatabaseException;
import com.biblioteca.demo.exception.ResouceNotFoundException;
import com.biblioteca.demo.model.Usuario;
import com.biblioteca.demo.repository.UsuarioRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    private UsuarioRepository usuarioRepository;
    public UsuarioService(UsuarioRepository usuarioRepository){
        this.usuarioRepository = usuarioRepository;
    }

    public Usuario inserir(Usuario usuario){
        return usuarioRepository.save(usuario);
    }

    public List<Usuario> findAll() {
        return usuarioRepository.findAll();
    }

    public Usuario findById(Long id) {
        Optional<Usuario> usuario = usuarioRepository.findById(id);
        return  usuario.orElseThrow(() -> new ResouceNotFoundException(id));
    }

    public void delete(Long id) {
        try {
            usuarioRepository.deleteById(id);
        } catch (EmptyResultDataAccessException e) {
            throw new ResouceNotFoundException(id);
        } catch (EntityNotFoundException e) {
            throw new DatabaseException(e.getMessage());
        }
    }

    public Usuario update(Long id, Usuario usuario){
        try{
            Usuario obj = usuarioRepository.getReferenceById(id);
            updateData(obj,usuario);
            return usuarioRepository.save(obj);
        } catch (EntityNotFoundException e){
            throw  new ResouceNotFoundException(id);
        }
    }

    public void updateData(Usuario usuario, Usuario obj){
        usuario.setEmail(obj.getEmail());
        usuario.setNome(obj.getNome());
    }
}
