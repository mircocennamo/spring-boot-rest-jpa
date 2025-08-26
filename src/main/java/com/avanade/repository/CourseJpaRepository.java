package com.avanade.repository;

import com.avanade.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CourseJpaRepository extends JpaRepository<Course, Long> {

    public Optional<Course> findByName(String name);

}
