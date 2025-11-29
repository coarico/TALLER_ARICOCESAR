package com.espe.course.repositories;

import com.espe.course.models_entities.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@Transactional
public interface CourseRepository extends JpaRepository<Course, Long> {

    List<Course> findByCategoryIgnoreCase(String category);

    List<Course> findByStatusIgnoreCase(String status);

    @Query("SELECT c FROM Course c WHERE " +
           "(:name IS NULL OR LOWER(c.name) LIKE LOWER(CONCAT('%', :name, '%'))) AND " +
           "(:category IS NULL OR LOWER(c.category) LIKE LOWER(CONCAT('%', :category, '%'))) AND " +
           "(:status IS NULL OR LOWER(c.status) = LOWER(:status))")
    List<Course> searchCourses(@Param("name") String name, 
                              @Param("category") String category, 
                              @Param("status") String status);

    @Query("SELECT COUNT(c) FROM Course c WHERE c.status = :status")
    long countByStatus(@Param("status") String status);

    @Query("SELECT c FROM Course c WHERE c.durationHours BETWEEN :minHours AND :maxHours")
    List<Course> findByDurationHoursBetween(@Param("minHours") Integer minHours, 
                                           @Param("maxHours") Integer maxHours);
}
