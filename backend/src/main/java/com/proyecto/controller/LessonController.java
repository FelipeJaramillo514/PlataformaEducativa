package com.proyecto.controller;

import com.proyecto.dto.LessonDTO;
import com.proyecto.model.Lesson;
import com.proyecto.service.LessonService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/lessons")
@Tag(name = "Lessons")
public class LessonController {
    private final LessonService lessonService;

    public LessonController(LessonService lessonService) { this.lessonService = lessonService; }

    @GetMapping
    public List<Lesson> all() { return lessonService.findAll(); }

    @GetMapping("/{id}")
    public Lesson one(@PathVariable Long id) { return lessonService.findById(id); }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Lesson> create(@Valid @RequestBody LessonDTO dto) {
        Lesson l = new Lesson();
        l.setTitle(dto.getTitle());
        l.setContent(dto.getContent());
        Lesson saved = lessonService.create(dto.getCourseId(), l);
        return ResponseEntity.created(URI.create("/api/lessons/"+saved.getId())).body(saved);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public Lesson update(@PathVariable Long id, @Valid @RequestBody LessonDTO dto) {
        Lesson data = new Lesson();
        data.setTitle(dto.getTitle());
        data.setContent(dto.getContent());
        return lessonService.update(id, data);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        lessonService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

