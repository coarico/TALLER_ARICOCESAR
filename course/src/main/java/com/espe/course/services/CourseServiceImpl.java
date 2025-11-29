package com.espe.course.services;

import com.espe.course.models_entities.Course;
import com.espe.course.repositories.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Implementación del servicio para la lógica de negocio CRUD de Course.
 */
@Service
@Transactional
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;

    @Autowired
    public CourseServiceImpl(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Override
    public <S extends Course> S save(S entity) {
        return courseRepository.save(entity);
    }

    @Override
    public <S extends Course> Iterable<S> saveAll(Iterable<S> entities) {
        return courseRepository.saveAll(entities);
    }

    @Override
    public Optional<Course> findById(Long id) {
        return courseRepository.findById(id);
    }

    @Override
    public boolean existsById(Long id) {
        return courseRepository.existsById(id);
    }

    @Override
    public Iterable<Course> findAll() {
        return courseRepository.findAll();
    }

    @Override
    public Page<Course> findAllPaginated(Pageable pageable) {
        return courseRepository.findAll(pageable);
    }

    @Override
    public Iterable<Course> findAllById(Iterable<Long> ids) {
        return courseRepository.findAllById(ids);
    }

    @Override
    public long count() {
        return courseRepository.count();
    }

    @Override
    public void deleteById(Long id) {
        courseRepository.deleteById(id);
    }

    @Override
    public void delete(Course entity) {
        courseRepository.delete(entity);
    }

    @Override
    public void deleteAllById(Iterable<? extends Long> ids) {
        courseRepository.deleteAllById(ids);
    }

    @Override
    public void deleteAll(Iterable<? extends Course> entities) {
        courseRepository.deleteAll(entities);
    }

    @Override
    public void deleteAll() {
        courseRepository.deleteAll();
    }

    @Override
    public List<Course> findByCategory(String category) {
        return courseRepository.findByCategoryIgnoreCase(category);
    }

    @Override
    public List<Course> findByStatus(String status) {
        return courseRepository.findByStatusIgnoreCase(status);
    }

    @Override
    public List<Course> searchCourses(String name, String category, String status) {
        return courseRepository.searchCourses(name, category, status);
    }

    @Override
    public long countByStatus(String status) {
        return courseRepository.countByStatus(status);
    }

    @Override
    public List<Course> findByDurationHoursBetween(Integer minHours, Integer maxHours) {
        return courseRepository.findByDurationHoursBetween(minHours, maxHours);
    }
}
