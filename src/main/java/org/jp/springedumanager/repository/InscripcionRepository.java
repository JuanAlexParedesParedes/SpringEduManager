package org.jp.springedumanager.repository;

import org.jp.springedumanager.model.Curso;
import org.jp.springedumanager.model.Estudiante;
import org.jp.springedumanager.model.Inscripcion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InscripcionRepository extends JpaRepository<Inscripcion, Long> {

    // Método generado automáticamente por Spring Data JPA para validar duplicados
    boolean existsByEstudianteAndCurso(Estudiante estudiante, Curso curso);
}