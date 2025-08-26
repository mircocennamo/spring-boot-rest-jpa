package com.avanade.exception;

public class CourseNotFoundException extends RuntimeException {

	public CourseNotFoundException(Long id) {
		super("course not find with id: " + id);
	}
	public CourseNotFoundException(String name) {
		super("course not find with name: " + name);
	}
}
