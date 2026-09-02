package org.jp.springedumanager.service;

import org.jp.springedumanager.model.Estudiante;
import org.jp.springedumanager.repository.EstudianteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class EstudianteService {

    private final EstudianteRepository estudianteRepository;

    // Inyección de dependencias por constructor
    public EstudianteService(EstudianteRepository estudianteRepository) {
        this.estudianteRepository = estudianteRepository;
    }

    public List<Estudiante> obtenerTodos() {
        return estudianteRepository.findAll();
    }

    public void guardar(Estudiante estudiante) {
        estudianteRepository.save(estudiante);
    }

    // Buscar estudiante por ID (si no existe, retorna null)
    public Estudiante obtenerPorId(Long id) {
        return estudianteRepository.findById(id).orElse(null);
    }

    // Eliminar estudiante por ID
    public void eliminar(Long id) {
        estudianteRepository.deleteById(id);
    }
}
