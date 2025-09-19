//Elaborar um programa para realizar o cálculo da área e o perímetro de um retângulo.
//Implementar métodos de leituras;
//Implementar método para calcular área;
//Implementar método para calcular perímetro;
//Implementar método para imprimir os dois resultados no mesmo método.
package atividade03calcularareae2p;

import java.util.Scanner;

/**
 *
 * @author Alana
 */
public class Atividade03CalcularAreaE2P {

    final static Scanner ler = new Scanner (System.in);
    public static void main(String[] args) {
      float ladoA = 0f;
      float ladoB = 0f;
      float area = 0f;
      float perimetro = 0f;
      
      ladoA = lerLados(ladoA);
      ladoB = lerLados(ladoB);
      
        area = calcularArea(ladoA, ladoB);
        perimetro = calcularPerimetro(ladoA, ladoB);
        imprimir(area, perimetro);
    }
    public static float lerLados(float var){
    System.out.println("Informe o valor do lado");
    var = ler.nextFloat();
        return var;
}
    public static float calcularArea(float ladoA, float ladoB) {
        float area = 0f;
        area = ladoA * ladoB;
        return area;
    }
    public static float calcularPerimetro(float ladoA, float ladoB) {
        float perimetro = 0f;
        perimetro = (ladoA * 2)+(ladoB * 2);
        return perimetro;
    }
    public static void imprimir(float area, float perimetro){
        System.out.println("Area : " +area);
        System.out.println("Perimetro : " + perimetro);
                
        
    }
}
