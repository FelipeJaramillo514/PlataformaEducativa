package com.proyecto.service;

import com.proyecto.model.Course;
import com.proyecto.repository.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {
    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public List<Course> findAll() { return courseRepository.findAll(); }
    public Course findById(Long id) { return courseRepository.findById(id).orElseThrow(() -> new RuntimeException("Course not found")); }
    public Course save(Course c) { return courseRepository.save(c); }
    public void delete(Long id) { courseRepository.deleteById(id); }
}

