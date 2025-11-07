package com.proyecto.patterns.facade;

import com.proyecto.model.Course;
import com.proyecto.model.Enrollment;
import com.proyecto.model.Lesson;
import com.proyecto.patterns.factory.ArticleCreator;
import com.proyecto.patterns.factory.Resource;
import com.proyecto.patterns.factory.VideoCreator;
import com.proyecto.patterns.prototype.CoursePrototype;
import com.proyecto.patterns.prototype.ProtoLesson;
import com.proyecto.service.CourseService;
import com.proyecto.service.EnrollmentService;
import com.proyecto.service.LessonService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class LearningFacade {
    private static final Logger log = LoggerFactory.getLogger(LearningFacade.class);
    private final EnrollmentService enrollmentService;
    private final CourseService courseService;
    private final LessonService lessonService;

    public LearningFacade(EnrollmentService enrollmentService, CourseService courseService, LessonService lessonService) {
        this.enrollmentService = enrollmentService;
        this.courseService = courseService;
        this.lessonService = lessonService;
    }

    public Enrollment enrollUserInCourse(Long userId, Long courseId) {
        return enrollmentService.enroll(userId, courseId);
    }

    public Course duplicateCourseFromTemplate(CoursePrototype template) {
        CoursePrototype copy = template.clone();
        Course c = new Course();
        c.setTitle(copy.getTitle()+" (Copy)");
        c.setDescription(copy.getDescription());
        c = courseService.save(c);
        for (ProtoLesson pl : copy.getLessons()) {
            Lesson l = new Lesson();
            l.setTitle(pl.getTitle());
            l.setContent(pl.getContent());
            lessonService.create(c.getId(), l);
        }
        return c;
    }

    public String renderIntroMaterials(String videoUrl, String articleMd) {
        Resource v = new VideoCreator(videoUrl).create();
        Resource a = new ArticleCreator(articleMd).create();
        return v.render() + a.render();
    }

    public void publishCourse(Long courseId) {
        Course course = courseService.findById(courseId);
        log.info("Publishing course: {}", course.getTitle());
    }
}

