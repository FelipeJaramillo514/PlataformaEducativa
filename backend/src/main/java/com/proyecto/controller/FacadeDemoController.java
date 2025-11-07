package com.proyecto.controller;

import com.proyecto.patterns.facade.LearningFacade;
import com.proyecto.patterns.prototype.CoursePrototype;
import com.proyecto.patterns.prototype.ProtoLesson;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/facade")
@Tag(name = "Facade Demo")
public class FacadeDemoController {
    private final LearningFacade facade;
    public FacadeDemoController(LearningFacade facade) { this.facade = facade; }

    @PostMapping("/duplicate-template")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> duplicateTemplate() {
        CoursePrototype template = new CoursePrototype("Java Básico", "Curso de introducción");
        template.addLesson(new ProtoLesson("Sintaxis", "Variables y tipos"));
        template.addLesson(new ProtoLesson("POO", "Clases y objetos"));
        return ResponseEntity.ok(facade.duplicateCourseFromTemplate(template));
    }

    @GetMapping("/render-intro")
    public Map<String, String> renderIntro() {
        String html = facade.renderIntroMaterials("https://cdn/video.mp4", "# Bienvenido");
        return Map.of("html", html);
    }
}

