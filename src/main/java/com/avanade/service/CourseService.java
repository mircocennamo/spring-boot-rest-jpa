package com.avanade.service;

import com.avanade.exception.CourseNotFoundException;
import com.avanade.model.Course;
import com.avanade.model.LevelStatus;
import com.avanade.repository.CourseJpaRepository;
import com.avanade.viewmodel.CourseVm;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * @author mirco.cennamo on 27/10/2023
 * @project spring-boot-rest-jpa
 */
@Service
@Slf4j
public class CourseService {


    private final CourseJpaRepository repository;


    public CourseService(CourseJpaRepository repository) {
        this.repository = repository;
    }

    public List<CourseVm> findAll(){
        return repository.findAll().stream().map(CourseVm::fromModel).collect(Collectors.toList());
    }

    public CourseVm findById(Long id) throws CourseNotFoundException{
        return CourseVm.fromModel(repository.findById(id).orElseThrow(() -> new CourseNotFoundException(id)));
    }

    public CourseVm save(CourseVm corseVm) {
        return CourseVm.fromModel(repository.save(CourseVm.toModel(corseVm)));
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }

    public void deleteAll() {
        repository.deleteAll();
    }

    public CourseVm findByName(String name) {
        Optional<Course> course = repository.findByName(name);
        if(course.isEmpty())
            throw new CourseNotFoundException(name);
        return CourseVm.fromModel(course.get());
    }


    public CourseVm update(Long id, @Valid CourseVm courseNew) {
       Optional<Course> courseOld =  repository.findById(id);
       if(courseOld.isEmpty())
           throw new CourseNotFoundException(id);
       courseOld.get().setName(courseNew.name());
       courseOld.get().setLevel(LevelStatus.valueOf(courseNew.levelStatus()));
       return CourseVm.fromModel(repository.save(courseOld.get()));

    }
}
