package com.proyecto.patterns.factory;

public class ArticleCreator extends ResourceCreator {
    private final String markdown;
    public ArticleCreator(String markdown) { this.markdown = markdown; }
    @Override public Resource create() { return new ArticleResource(markdown); }
}

