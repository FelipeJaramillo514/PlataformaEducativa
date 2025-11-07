package com.proyecto.service;

import com.proyecto.model.Course;
import com.proyecto.model.Enrollment;
import com.proyecto.model.User;
import com.proyecto.repository.CourseRepository;
import com.proyecto.repository.EnrollmentRepository;
import com.proyecto.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EnrollmentService {
    private final EnrollmentRepository enrollmentRepository;
    private final UserRepository userRepository;
    private final CourseRepository courseRepository;

    public EnrollmentService(EnrollmentRepository enrollmentRepository, UserRepository userRepository, CourseRepository courseRepository) {
        this.enrollmentRepository = enrollmentRepository;
        this.userRepository = userRepository;
        this.courseRepository = courseRepository;
    }

    public Enrollment enroll(Long userId, Long courseId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        Course course = courseRepository.findById(courseId).orElseThrow(() -> new RuntimeException("Course not found"));
        Enrollment e = new Enrollment();
        e.setUser(user);
        e.setCourse(course);
        e.setActive(true);
        return enrollmentRepository.save(e);
    }

    public List<Enrollment> all() { return enrollmentRepository.findAll(); }
}

