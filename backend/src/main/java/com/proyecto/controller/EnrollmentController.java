package com.proyecto.controller;

import com.proyecto.model.Enrollment;
import com.proyecto.service.EnrollmentService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/enrollments")
@Tag(name = "Enrollments")
public class EnrollmentController {
    private final EnrollmentService enrollmentService;

    public EnrollmentController(EnrollmentService enrollmentService) { this.enrollmentService = enrollmentService; }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public List<Enrollment> all() { return enrollmentService.all(); }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public ResponseEntity<Enrollment> enroll(@RequestParam Long userId, @RequestParam Long courseId) {
        Enrollment e = enrollmentService.enroll(userId, courseId);
        return ResponseEntity.created(URI.create("/api/enrollments/"+e.getId())).body(e);
    }
}

