
package uri_1011;

import java.util.Scanner;

public class Main {

    final static Scanner LER = new Scanner(System.in);
    
    public static void main(String[] args) {
        double raio = 0;
        double PI = 3.14159;
        double volume = 0;
        
        raio = lerRaio(raio);
        volume = calcularVolume(raio, PI);
        imprimirVolume(volume);
        
    }
    public static double lerRaio(double raio){
        raio = LER.nextDouble();
        return raio;
    }
    public static double calcularVolume(double raio, double PI){
        double resultado = 0;
        resultado = (4.0/3) * PI * ((raio * raio)* raio) ;
        return resultado;
    }
    public static void imprimirVolume(double volume){
        System.out.format("VOLUME = %.3f\n",volume);
    }
}
