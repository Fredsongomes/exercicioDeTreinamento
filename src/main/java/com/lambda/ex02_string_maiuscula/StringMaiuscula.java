package com.lambda.ex02_string_maiuscula;

interface Transformador {
    String transforma(String s);
}

public class StringMaiuscula {

    static void main(String[] args) {
        Transformador toUpperCase = s -> s.toUpperCase();
        System.out.println(toUpperCase.transforma("Fredson"));
    }
}
