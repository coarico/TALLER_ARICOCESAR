package com.espe.course.services;

import com.espe.course.models_entities.Course;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

/**
 * Interfaz del servicio para la lógica de negocio CRUD de Course.
 */
public interface CourseService {
    
    // Guarda un curso
    <S extends Course> S save(S entity);

    // Guarda una lista de cursos
    <S extends Course> Iterable<S> saveAll(Iterable<S> entities);

    // Busca un curso por ID
    Optional<Course> findById(Long id);

    // Verifica si existe un curso por ID
    boolean existsById(Long id);

    // Obtiene todos los cursos
    Iterable<Course> findAll();

    // Obtiene todos los cursos paginados
    Page<Course> findAllPaginated(Pageable pageable);

    // Obtiene todos los cursos por una lista de IDs
    Iterable<Course> findAllById(Iterable<Long> ids);

    // Cuenta el total de cursos
    long count();

    // Elimina un curso por ID
    void deleteById(Long id);

    // Elimina un curso por entidad
    void delete(Course entity);

    // Elimina todos los cursos por una lista de IDs
    void deleteAllById(Iterable<? extends Long> ids);

    // Elimina todos los cursos por una lista de entidades
    void deleteAll(Iterable<? extends Course> entities);

    // Elimina todos los cursos
    void deleteAll();

    // Busca cursos por categoría
    List<Course> findByCategory(String category);

    // Busca cursos por estado
    List<Course> findByStatus(String status);

    // Busca cursos por criterios múltiples
    List<Course> searchCourses(String name, String category, String status);

    // Cuenta cursos por estado
    long countByStatus(String status);

    // Busca cursos por rango de duración
    List<Course> findByDurationHoursBetween(Integer minHours, Integer maxHours);
}
