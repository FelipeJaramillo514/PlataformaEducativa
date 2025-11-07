package com.proyecto.patterns.prototype;

import java.util.ArrayList;
import java.util.List;

public class CoursePrototype implements Cloneable {
    private String title;
    private String description;
    private List<ProtoLesson> lessons = new ArrayList<>();

    public CoursePrototype(String title, String description) {
        this.title = title; this.description = description;
    }

    public void addLesson(ProtoLesson l) { lessons.add(l); }
    public List<ProtoLesson> getLessons() { return lessons; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }

    @Override
    public CoursePrototype clone() {
        CoursePrototype copy = new CoursePrototype(this.title, this.description);
        for (ProtoLesson l : lessons) { copy.addLesson(l.clone()); }
        return copy;
    }
}

