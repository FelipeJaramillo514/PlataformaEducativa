package com.proyecto.patterns;

import com.proyecto.model.Course;
import com.proyecto.patterns.facade.LearningFacade;
import com.proyecto.patterns.prototype.CoursePrototype;
import com.proyecto.patterns.prototype.ProtoLesson;
import com.proyecto.service.CourseService;
import com.proyecto.service.EnrollmentService;
import com.proyecto.service.LessonService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StubCourseService extends CourseService {
    public StubCourseService() { super(null); }
    private Course last;
    @Override public Course save(Course c) { this.last = c; c.setId(1L); return c; }
    @Override public Course findById(Long id) { return last; }
}

class StubLessonService extends LessonService {
    public StubLessonService() { super(null, null); }
    @Override public com.proyecto.model.Lesson create(Long courseId, com.proyecto.model.Lesson lesson) { lesson.setId(1L); return lesson; }
}

class StubEnrollmentService extends EnrollmentService {
    public StubEnrollmentService() { super(null, null, null); }
}

public class FacadeTest {
    @Test
    void duplicateFromPrototype() {
        LearningFacade facade = new LearningFacade(new StubEnrollmentService(), new StubCourseService(), new StubLessonService());
        CoursePrototype template = new CoursePrototype("Patterns", "GoF");
        template.addLesson(new ProtoLesson("Factory", "..."));
        Course c = facade.duplicateCourseFromTemplate(template);
        assertNotNull(c.getId());
    }
}

