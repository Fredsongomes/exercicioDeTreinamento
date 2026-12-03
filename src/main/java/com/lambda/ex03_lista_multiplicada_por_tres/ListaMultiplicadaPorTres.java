package com.lambda.ex03_lista_multiplicada_por_tres;

import java.util.Arrays;
import java.util.List;

public class ListaMultiplicadaPorTres {

    static void main(String[] args) {
        List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5);
        numeros.replaceAll(n -> n * 3);
        System.out.println(numeros);

    }
}
