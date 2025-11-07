package com.proyecto.patterns.factory;

public class ArticleResource implements Resource {
    private final String markdown;
    public ArticleResource(String markdown) { this.markdown = markdown; }
    public String render() { return "<article>"+markdown+"</article>"; }
    public String getType() { return "article"; }
}

