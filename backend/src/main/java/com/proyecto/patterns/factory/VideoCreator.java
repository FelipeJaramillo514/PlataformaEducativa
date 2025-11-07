package com.proyecto.patterns.factory;

public class VideoCreator extends ResourceCreator {
    private final String url;
    public VideoCreator(String url) { this.url = url; }
    @Override public Resource create() { return new VideoResource(url); }
}

