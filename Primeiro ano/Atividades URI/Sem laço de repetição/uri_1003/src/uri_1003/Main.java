/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package uri_1003;

import java.util.Scanner;

/**
 *
 * @author ALUNO
 */
public class Main {
final static Scanner LER = new Scanner(System.in);
    public static void main(String[] args) {
       int a = 0;
       int b = 0;
       int soma = 0;
       
       a = lerValores(a);
       b = lerValores(b);
       soma = calcular(a, b);
       
        imprimirSoma(soma);
    }
    public static int  lerValores(int val){
        val = LER.nextInt();
                return val;
    }
    public static int calcular(int a, int b){
        int soma = 0;
        soma = a + b;
        return soma;
    }
    public static void imprimirSoma(int soma){
        System.out.println("SOMA = " + soma);
    }
}
