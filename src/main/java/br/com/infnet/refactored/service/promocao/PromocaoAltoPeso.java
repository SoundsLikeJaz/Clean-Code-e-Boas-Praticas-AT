package br.com.infnet.refactored.domain;

public class Promocoes {
    private static final int PESO_MINIMO_FRETE_PROMOCIONAL = 10;

    public static double aplicarFretePromocional(double peso) {
        if(peso > PESO_MINIMO_FRETE_PROMOCIONAL) return peso -1;
        return peso;
    }
}
