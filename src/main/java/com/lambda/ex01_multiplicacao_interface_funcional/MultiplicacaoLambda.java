package com.lambda.ex01_multiplicacao_interface_funcional;

interface Multiplicação {
    int multiplicacao(int a, int b);
}

public class MultiplicacaoLambda {

    static void main(String[] args) {
        Multiplicação mult = (a, b) -> a * b;
        System.out.println(mult.multiplicacao(5,3));
    }

}
