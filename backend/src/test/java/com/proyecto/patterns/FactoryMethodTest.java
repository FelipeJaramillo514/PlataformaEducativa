package com.proyecto.patterns;

import com.proyecto.patterns.factory.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FactoryMethodTest {
    @Test
    void createsDifferentResources() {
        Resource v = new VideoCreator("https://video").create();
        Resource a = new ArticleCreator("Hello").create();
        Resource q = new QuizCreator(5).create();
        assertEquals("video", v.getType());
        assertEquals("article", a.getType());
        assertEquals("quiz", q.getType());
        assertTrue(v.render().contains("video"));
    }
}

