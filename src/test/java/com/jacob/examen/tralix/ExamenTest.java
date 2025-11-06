package com.jacob.examen.tralix;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ExamenTest {

    @Test
    public void testContarVocales(){
        assertEquals(4, Examen.contarVocales("Hola Mundo"));
        assertEquals(2, Examen.contarVocales("Java"));
        assertEquals(0, Examen.contarVocales(null));
    }

    @Test
    public void encontrarMayor(){
        assertEquals(20, Examen.encontrarMayor(new int[]{10, 5, 20, 8}));
        assertEquals(-1, Examen.encontrarMayor(new int[]{-1, -5, -2}));

        assertThrows(IllegalArgumentException.class, () -> {
            Examen.encontrarMayor(new int[]{});
        });
    }

    @Test
    public void filtrarNumeroPares(){
        List<Integer> resultado = Examen.filtrarNumerosPares(Arrays.asList(1, 2, 3, 4, 5));
        assertEquals(Arrays.asList(2, 4), resultado);

        List<Integer> vacio = Examen.filtrarNumerosPares(Arrays.asList(1, 3, 5));
        assertEquals(Collections.emptyList(), vacio);
    }
}
