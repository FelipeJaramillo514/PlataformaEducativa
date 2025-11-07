package com.proyecto.patterns.mediator;

public abstract class Colleague {
    protected ClassroomMediator mediator;
    void setMediator(ClassroomMediator mediator) { this.mediator = mediator; }
}

