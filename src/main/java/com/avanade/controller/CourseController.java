package com.avanade.controller;


import com.avanade.model.Course;
import com.avanade.service.CourseService;
import com.avanade.viewmodel.CourseVm;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;


@RestController
@RequestMapping("avanade")
@Slf4j
class CourseController {


	private final CourseService courseService;

	public CourseController(CourseService courseService) {
		this.courseService = courseService;
	}

	@GetMapping("/courses")
	ResponseEntity<List<CourseVm>> all() {
		log.info("API Request to get all courses");
		return  ResponseEntity.ok(courseService.findAll());
	}


	@Operation(summary = "Get a Course by its id")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "Found the course",
					content = { @Content(mediaType = "application/json",
							schema = @Schema(implementation = Course.class)) }),
			@ApiResponse(responseCode = "400", description = "Invalid id supplied",
					content = @Content),
			@ApiResponse(responseCode = "404", description = "Course not found",
					content = @Content) })
	@GetMapping("/course/retrieveById/{id}")
	ResponseEntity<CourseVm> id(@PathVariable Long id) {
		log.info("API Request to get course by id");
		
		return ResponseEntity.ok(courseService.findById(id));
	}


	@Operation(summary = "Get a Course by its name")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "Found the course",
					content = { @Content(mediaType = "application/json",
							schema = @Schema(implementation = Course.class)) }),
			@ApiResponse(responseCode = "400", description = "Invalid name supplied",
					content = @Content),
			@ApiResponse(responseCode = "404", description = "Course not found",
					content = @Content) })
	@GetMapping("/course/retrieveByName/{name}")
	ResponseEntity<CourseVm> name(@PathVariable String name) {
		log.info("API Request to get course by name");

		return ResponseEntity.ok(courseService.findByName(name));
	}

	@Operation(summary = "create a Course by its name")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "201", description = "Created  course",
					content = { @Content(mediaType = "application/json",
							schema = @Schema(implementation = Course.class)) }),
			 })
	@PostMapping("/course/new")
	public ResponseEntity<CourseVm> create(@Valid @RequestBody CourseVm corseVm,
										   UriComponentsBuilder uriBuilder) {
		log.info("API Request to create a new course");
		CourseVm courseVM = courseService.save(corseVm);
		// costruisco l’URI della risorsa creata
		var location = uriBuilder
				.path("/avanade/course/retrieveByName/{name}")
				.buildAndExpand(courseVM.name())
				.toUri();

		return ResponseEntity.created(location).body(courseVM);

	}

	@PutMapping("/course/update/{id}")
	public ResponseEntity<CourseVm> update(@PathVariable Long id, @Valid @RequestBody CourseVm corseVm) {
		return ResponseEntity.ok(courseService.update(id, corseVm));
	}

	@DeleteMapping("/course/delete/{id}")
	public ResponseEntity<String> delete(@PathVariable Long id) {
		courseService.deleteById(id);
		return ResponseEntity.ok("Course deleted successfully");
	}
}
