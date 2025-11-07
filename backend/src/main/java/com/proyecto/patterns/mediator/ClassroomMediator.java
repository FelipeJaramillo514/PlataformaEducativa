package com.proyecto.patterns.mediator;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ClassroomMediator {
    private static final Logger log = LoggerFactory.getLogger(ClassroomMediator.class);
    private Instructor instructor;
    private Student student;
    private Notifier notifier;

    public void registerInstructor(Instructor instructor) { this.instructor = instructor; instructor.setMediator(this); }
    public void registerStudent(Student student) { this.student = student; student.setMediator(this); }
    public void registerNotifier(Notifier notifier) { this.notifier = notifier; notifier.setMediator(this); }

    void onQuestion(String question) {
        log.info("Mediator routing question: {}", question);
        if (instructor != null) instructor.receiveQuestion(question);
        if (notifier != null) notifier.notify("New question: "+question);
    }

    void onAnswer(String answer) {
        log.info("Mediator routing answer: {}", answer);
        if (student != null) student.receiveAnswer(answer);
        if (notifier != null) notifier.notify("New answer: "+answer);
    }
}

