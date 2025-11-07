package com.proyecto.patterns.mediator;

public class Student extends Colleague {
    private String lastAnswer;
    public void ask(String q) { mediator.onQuestion(q); }
    public void receiveAnswer(String a) { this.lastAnswer = a; }
    public String getLastAnswer() { return lastAnswer; }
}

