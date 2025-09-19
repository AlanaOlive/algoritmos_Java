/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package uri_1006;

import java.util.Scanner;

/**
 *
 * @author Alana
 */
public class Main {

    final static Scanner LER = new Scanner(System.in);

    public static void main(String[] args) {
        double a = 0;
        double b = 0;
        double c = 0;
        double media = 0;

        a = lerValores(a);
        b = lerValores(b);
        c = lerValores(c);

        media = calcularMedia(a, b, c);

        imprimirResultado(media);

    }

    public static double lerValores(double val) {
        val = LER.nextDouble();
        return val;
    }

    public static double calcularMedia(double a, double b, double c) {
        double media = 0;
        media = (a * 2 + b * 3 + c * 5) / 10;
        return media;
    }

    public static void imprimirResultado(double resultado) {
        System.out.format("MEDIA = %.1f \n", resultado);
    }
}
