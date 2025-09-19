/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package calcularareatrapezio;

import java.util.Scanner;

/**
 *
 * @author ALUNO
 */
public class CalcularAreaTrapezio {

    final static Scanner ler = new Scanner(System.in);

    public static void main(String[] args) {
        float baseMenor = 0f;
        float baseMaior = 0f;
        float altura = 0f;
        float area = 0f;
        float perimetro = 0f;
        float ladoA = 0f;
        float ladoB = 0f;

        System.out.println("Base menor  ");
        baseMenor = lerValores(baseMenor);
        System.out.println("Base maior  ");
        baseMaior = lerValores(baseMaior);
        System.out.println("Altura ");
        altura = lerValores(altura);
        System.out.println("Lado A ");
        ladoA = lerValores(ladoA);
        System.out.println("Lado B ");
        ladoB = lerValores(ladoB);
        area = calcularArea(baseMaior, baseMenor, altura);
        perimetro = calcularPerimetro(baseMaior, baseMenor, ladoA, ladoB);

        imprimirResultados(area, perimetro);

    }

    public static float lerValores(float var) {
        System.out.println("Informe o valor : ");
        var = ler.nextFloat();
        return var;
    }

    public static float calcularArea(float baseMaior, float baseMenor, float altura) {
        float area = 0f;
        area = (baseMaior + baseMenor) / 2 * altura;
        return area;
    }

    public static float calcularPerimetro(float baseMaior, float baseMenor, float ladoA, float ladoB) {
        float perimetro = 0f;
        perimetro = baseMaior + baseMenor + ladoA + ladoB;
        return perimetro;
    }

    public static void imprimirResultados(float area, float perimetro) {
        System.out.println("Area = " + area);
        System.out.println("Perimetro = " + perimetro);
    }
}
