/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package uri1002;

import java.util.Scanner;


public class Main{

   final static Scanner LER = new Scanner(System.in);
   
    public static void main(String[] args) {
        double raio = 0;
        double PI = 3.14159;
        double area = 0;
        
        raio = lerRaio(raio);
        area = calcularArea(raio, PI);
        
       imprimirArea(area);
    }
    public static double lerRaio(double r){
        r = LER.nextDouble();
        return r;
    }
    public static double calcularArea(double raio, double PI){
        double resultado = 0f;
        resultado = (raio * raio) * PI;
        return resultado;
    }
    public static void imprimirArea(double area){
        System.out.format("A = %.4f \n", area );
    }
}