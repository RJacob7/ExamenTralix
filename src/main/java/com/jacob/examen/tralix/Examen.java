package com.jacob.examen.tralix;

import java.util.ArrayList;
import java.util.List;

public class Examen {

    //ejercicio 1 contar vocales de un texto
    public static int contarVocales(String texto){
        if (texto == null) return 0;

        int contador = 0;
        String textoLower = texto.toLowerCase(); //todo lo haremos minusculas

        for (int i = 0; i < textoLower.length(); i ++){
            char c = textoLower.charAt(i);
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') contador++;
        }
        return contador;
    }

    //ejercicio 2 encontrar numero mayor
    public static int encontrarMayor(int[] numeros) {
        if (numeros == null || numeros.length == 0) {
            throw new IllegalArgumentException("El arreglo no puede ser nulo o vacío");
        }

        int mayor = numeros[0];
        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] > mayor) {
                mayor = numeros[i];
            }
        }
        return mayor;
    }

    //ejercicio 3 filtrar numeros pares
    public static List<Integer> filtrarNumerosPares(List<Integer> numeros) {
        List<Integer> pares = new ArrayList<>(); //cro lista donde guardaremos los numeros pares

        if (numeros == null) {
            return pares;
        }

        for (Integer numero : numeros) {
            if (numero != null && numero % 2 == 0) {
                pares.add(numero);
            }
        }
        return pares;
    }

}
