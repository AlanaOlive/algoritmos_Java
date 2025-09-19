/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package uri_1008;

import java.util.Scanner;

public class Main {

    final static Scanner LER = new Scanner(System.in);

    public static void main(String[] args) {
        int numero = 0;
        int horasTrab = 0;
        float valorGanho = 0f;
        float salario = 0f;

        numero = lerValores(numero);
        horasTrab = lerValores(horasTrab);
        valorGanho = lerValorGanho(valorGanho);

        salario = calcularSalario(horasTrab, valorGanho);
        imprimir(numero, salario);

    }

    public static int lerValores(int val) {
        val = LER.nextInt();
        return val;
    }

    public static float lerValorGanho(float val) {
        val = LER.nextFloat();
        return val;
    }

    public static float calcularSalario(int horas, float valorGanho) {
        float salario = 0f;
        salario = (float) (horas * valorGanho);
        return salario;
    }

    public static void imprimir(int numero, float salario) {
        System.out.println("NUMBER = "+numero);
        System.out.format("SALARY = U$ %.2f\n",salario);

    }

}
