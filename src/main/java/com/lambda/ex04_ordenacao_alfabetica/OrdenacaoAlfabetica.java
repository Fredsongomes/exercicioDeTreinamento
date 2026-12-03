package com.lambda.ex04_ordenacao_alfabetica;

import java.util.Arrays;
import java.util.List;

public class OrdenacaoAlfabetica {

    static void main(String[] args) {
        List<String> nomes = Arrays.asList("Lucas", "Maria", "João", "Ana");
        nomes.sort((a, b) -> a.compareTo(b));
        System.out.println(nomes);
    }
}
