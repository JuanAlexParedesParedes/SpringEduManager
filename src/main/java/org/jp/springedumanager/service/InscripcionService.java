package org.jp.springedumanager.service;

import org.jp.springedumanager.model.Inscripcion;
import org.jp.springedumanager.repository.InscripcionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InscripcionService {

    private final InscripcionRepository inscripcionRepository;

    public InscripcionService(InscripcionRepository inscripcionRepository) {
        this.inscripcionRepository = inscripcionRepository;
    }

    public List<Inscripcion> obtenerTodas() {
        return inscripcionRepository.findAll();
    }

    public Inscripcion obtenerPorId(Long id) {
        return inscripcionRepository.findById(id).orElse(null);
    }

    // Retorna true si se guarda con éxito, false si ya existe la inscripción
    public boolean guardar(Inscripcion inscripcion) {
        if (inscripcion.getId() == null &&
                inscripcionRepository.existsByEstudianteAndCurso(inscripcion.getEstudiante(), inscripcion.getCurso())) {
            return false; // Ya está inscrito en este curso
        }

        inscripcionRepository.save(inscripcion);
        return true;
    }

    public void eliminar(Long id) {
        inscripcionRepository.deleteById(id);
    }
}