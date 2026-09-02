package org.jp.springedumanager.service;

import org.jp.springedumanager.model.Curso;
import org.jp.springedumanager.repository.CursoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class CursoService {
    private final CursoRepository cursoRepository;

    public CursoService(CursoRepository cursoRepository) {
        this.cursoRepository = cursoRepository;
    }

    public List<Curso> obtenerTodos() {
        return cursoRepository.findAll();
    }

    public void guardar(Curso curso) {
        cursoRepository.save(curso);
    }

    // Buscar curso por ID
    public Curso obtenerPorId(Long id) {
        return cursoRepository.findById(id).orElse(null);
    }

    // Eliminar curso por ID
    public void eliminar(Long id) {
        cursoRepository.deleteById(id);
    }
}
