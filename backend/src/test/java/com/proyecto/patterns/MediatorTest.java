package com.proyecto.patterns;

import com.proyecto.patterns.mediator.ClassroomMediator;
import com.proyecto.patterns.mediator.Instructor;
import com.proyecto.patterns.mediator.Notifier;
import com.proyecto.patterns.mediator.Student;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MediatorTest {
    @Test
    void routesMessages() {
        ClassroomMediator mediator = new ClassroomMediator();
        Student s = new Student();
        Instructor i = new Instructor();
        Notifier n = new Notifier();
        mediator.registerStudent(s);
        mediator.registerInstructor(i);
        mediator.registerNotifier(n);
        s.ask("What is OOP?");
        assertNotNull(s.getLastAnswer());
        assertTrue(n.getLastNotification().contains("answer"));
    }
}

