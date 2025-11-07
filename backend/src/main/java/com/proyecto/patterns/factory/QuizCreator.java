package com.proyecto.patterns.factory;

public class QuizCreator extends ResourceCreator {
    private final int questions;
    public QuizCreator(int questions) { this.questions = questions; }
    @Override public Resource create() { return new QuizResource(questions); }
}

