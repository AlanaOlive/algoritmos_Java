/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package areacircunferencia;

import java.util.Scanner;

/**
 *
 * @author Alana
 */
public class AreaCircunferencia {

    final static Scanner ler = new Scanner(System.in);
    public static void main(String[] args) {
        float perimetro = 0f;
        float area = 0f;
        float raio = 0f;
        float PI = 3.1415f;
        
        
        raio = lerValor(raio);
        perimetro = calcularPerimetro(raio, PI);
        area = calcularArea(raio, PI);
        
        imprimir(area, perimetro);
        
        
    }
    public static float lerValor(float var){
        System.out.println("Raio = ");
        var = ler.nextFloat();
        return var;
    }
    public static float calcularPerimetro(float raio, float PI){
        float resultado = 0f;
        resultado = (2* PI) * raio;
        return resultado;
                
    }
    public static float calcularArea(float raio, float PI){
        float area = 0f;
        area = PI * (raio * raio);
        return area;
    }
    public static void imprimir(float area, float perimetro){
        System.out.println("Area = " + area);
        System.out.println("Perimetro = " + perimetro);
    }
    
}
