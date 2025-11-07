package com.proyecto.controller;

import com.proyecto.dto.CourseDTO;
import com.proyecto.model.Course;
import com.proyecto.service.CourseService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/courses")
@Tag(name = "Courses")
public class CourseController {
    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public List<Course> all() { return courseService.findAll(); }

    @GetMapping("/{id}")
    public Course one(@PathVariable Long id) { return courseService.findById(id); }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Course> create(@Valid @RequestBody CourseDTO dto) {
        Course c = new Course();
        c.setTitle(dto.getTitle());
        c.setDescription(dto.getDescription());
        Course saved = courseService.save(c);
        return ResponseEntity.created(URI.create("/api/courses/"+saved.getId())).body(saved);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public Course update(@PathVariable Long id, @Valid @RequestBody CourseDTO dto) {
        Course c = courseService.findById(id);
        c.setTitle(dto.getTitle());
        c.setDescription(dto.getDescription());
        return courseService.save(c);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        courseService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

