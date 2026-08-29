package org.jp.springedumanager.repository;

import org.jp.springedumanager.model.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface EstudianteRepository  extends JpaRepository<Estudiante, Long>{

// Spring Data JPA ya incluye métodos básicos de CRUD (guardar, buscar, eliminar)
// Si quisieras buscar por email, solo añadirías: Estudiante findByEmail(String email);

}
