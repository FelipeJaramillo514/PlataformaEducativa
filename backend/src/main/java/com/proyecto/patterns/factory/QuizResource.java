package com.proyecto.patterns.factory;

public class QuizResource implements Resource {
    private final int questions;
    public QuizResource(int questions) { this.questions = questions; }
    public String render() { return "<quiz q='"+questions+"'></quiz>"; }
    public String getType() { return "quiz"; }
}

