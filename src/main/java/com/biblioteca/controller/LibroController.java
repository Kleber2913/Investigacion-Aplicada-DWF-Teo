
package com.biblioteca.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;

import com.biblioteca.model.Libro;
import com.biblioteca.repository.LibroRepository;

@RestController
@RequestMapping("/libros")
@CrossOrigin("*")
public class LibroController {

    @Autowired
    private LibroRepository repository;

    @PostMapping
    public Libro guardar(@RequestBody Libro libro) {
        return repository.save(libro);
    }

    @GetMapping
    public List<Libro> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Libro buscar(@PathVariable String id) {
        return repository.findById(id).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable String id) {
        repository.deleteById(id);
    }
}
