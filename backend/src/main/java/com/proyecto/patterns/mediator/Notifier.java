package com.proyecto.patterns.mediator;

public class Notifier extends Colleague {
    private String lastNotification;
    public void notify(String m) { this.lastNotification = m; }
    public String getLastNotification() { return lastNotification; }
}

