package com.proyecto.patterns;

import com.proyecto.patterns.prototype.CoursePrototype;
import com.proyecto.patterns.prototype.ProtoLesson;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PrototypeTest {
    @Test
    void deepCloneCourse() {
        CoursePrototype template = new CoursePrototype("Java", "Intro");
        template.addLesson(new ProtoLesson("L1", "C1"));
        CoursePrototype copy = template.clone();
        assertNotSame(template, copy);
        assertEquals(template.getLessons().size(), copy.getLessons().size());
        assertNotSame(template.getLessons().get(0), copy.getLessons().get(0));
    }
}

