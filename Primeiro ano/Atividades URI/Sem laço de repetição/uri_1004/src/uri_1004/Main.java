/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package uri_1004;

import java.util.Scanner;

/**
 *
 * @author ALUNO
 */
public class Main {

   final static Scanner ler = new Scanner(System.in);
    public static void main(String[] args) {
        int valorA = 0;
        int valorB = 0;
        int prod = 0;
        
        valorA = lerValores(valorA);
        valorB = lerValores(valorB);
        
        prod = multiplicar(valorA, valorB);
        
        imprimir(prod);
        
    }
    public static int lerValores(int val){
        val = ler.nextInt();
        return val;
    }
    public static int multiplicar(int a, int b){
        int resultado = 0;
        resultado = a * b;
        return resultado;
    }
    public static void imprimir(int resultado){
        System.out.println("PROD = " +resultado);
    }
}
