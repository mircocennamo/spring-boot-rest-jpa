package com.avanade.viewmodel;

import com.avanade.model.Course;
import com.avanade.model.LevelStatus;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * @author mirco.cennamo on 08/11/2023
 * @project spring-boot-rest-jpa
 */
public record CourseVm(@NotNull
                      @Size(min = 2, message = "Name should have at least 2 characters")
                      String name,
                       @NotNull
                      String levelStatus) {

    public static CourseVm fromModel(Course course) {
       return new CourseVm(course.getName(), course.getLevel().name());
    }
    public static Course toModel(CourseVm corseVm) {
        return new Course(corseVm.name(), LevelStatus.valueOf(corseVm.levelStatus()));
    }

}


