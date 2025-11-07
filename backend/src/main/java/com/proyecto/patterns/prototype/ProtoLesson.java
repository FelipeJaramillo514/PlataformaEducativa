package com.proyecto.patterns.prototype;

public class ProtoLesson implements Cloneable {
    private String title;
    private String content;

    public ProtoLesson(String title, String content) { this.title = title; this.content = content; }
    public String getTitle() { return title; }
    public String getContent() { return content; }

    @Override
    public ProtoLesson clone() {
        return new ProtoLesson(this.title, this.content);
    }
}

