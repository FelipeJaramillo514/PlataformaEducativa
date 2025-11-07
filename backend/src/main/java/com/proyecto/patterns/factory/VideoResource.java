package com.proyecto.patterns.factory;

public class VideoResource implements Resource {
    private final String url;
    public VideoResource(String url) { this.url = url; }
    public String render() { return "<video src='"+url+"'></video>"; }
    public String getType() { return "video"; }
}

