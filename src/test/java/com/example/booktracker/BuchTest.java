package com.example.booktracker;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BuchTest {

    @Test
    void testBuchGetterUndSetter(){
        Buch buch = new Buch("Dune", "Frank Herbert", 5);
        buch.setId(1L);

        assertEquals(1L, buch.getId());
        assertEquals("Dune", buch.getTitel());
        assertEquals("Frank Herbert", buch.getAutor());
        assertEquals(5, buch.getBewertung());
    }
}
