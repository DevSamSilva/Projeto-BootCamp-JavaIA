package com.biblioteca.demo.exception;

public class ResouceNotFoundException extends RuntimeException {
    public ResouceNotFoundException(Long id ) {
        super("livroRepository.findById(id)" + id);
    }
}
