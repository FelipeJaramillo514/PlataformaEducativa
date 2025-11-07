package com.proyecto.patterns.mediator;

public class Instructor extends Colleague {
    public void receiveQuestion(String q) { mediator.onAnswer("Answer to: "+q); }
}

