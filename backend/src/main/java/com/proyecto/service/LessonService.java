package com.proyecto.service;

import com.proyecto.model.Course;
import com.proyecto.model.Lesson;
import com.proyecto.repository.CourseRepository;
import com.proyecto.repository.LessonRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LessonService {
    private final LessonRepository lessonRepository;
    private final CourseRepository courseRepository;

    public LessonService(LessonRepository lessonRepository, CourseRepository courseRepository) {
        this.lessonRepository = lessonRepository;
        this.courseRepository = courseRepository;
    }

    public List<Lesson> findAll() { return lessonRepository.findAll(); }
    public Lesson findById(Long id) { return lessonRepository.findById(id).orElseThrow(() -> new RuntimeException("Lesson not found")); }

    public Lesson create(Long courseId, Lesson lesson) {
        Course c = courseRepository.findById(courseId).orElseThrow(() -> new RuntimeException("Course not found"));
        lesson.setCourse(c);
        return lessonRepository.save(lesson);
    }

    public Lesson update(Long id, Lesson data) {
        Lesson l = findById(id);
        l.setTitle(data.getTitle());
        l.setContent(data.getContent());
        return lessonRepository.save(l);
    }

    public void delete(Long id) { lessonRepository.deleteById(id); }
}

