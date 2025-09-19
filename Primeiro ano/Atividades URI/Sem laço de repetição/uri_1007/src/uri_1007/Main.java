/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package uri_1007;

import java.util.Scanner;

/**
 *
 * @author Alana
 */
public class Main {

   final static Scanner LER = new Scanner(System.in);
   
    public static void main(String[] args) {
       int a = 0;
       int b = 0;
       int c = 0;
       int d = 0;
       int diferenca = 0;
       
       a = lerValores(a);
       b = lerValores(b);
       c = lerValores(c);
       d = lerValores(d);
       
        diferenca = calcularDiferenca(a, b, c, d);
        imprimir(diferenca);
    }
    public static int lerValores(int val){
        val = LER.nextInt();
        return val;
    }
    public static int calcularDiferenca(int a, int b, int c, int d){
        int resultado = 0;
        resultado = (a * b-c * d);
        return resultado;
    }
    public static void imprimir(int resultado){
        System.out.println("DIFERENCA = " +resultado);
    }
}
