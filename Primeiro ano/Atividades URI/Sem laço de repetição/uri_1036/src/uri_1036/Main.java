
package uri_1036;

import static java.lang.Math.pow;
import static java.lang.Math.sqrt;
import java.util.Scanner;


public class Main {

    final static Scanner LER = new Scanner(System.in);
    
    public static void main(String[] args) {
      double a = 0;
      double b = 0;
      double c = 0;
      double x1 = 0;
      double x2 = 0;
      double discr = 0;
      
      a = lerValores(a);
      b = lerValores(b);
      c = lerValores(c);
      
      discr = calcularDiscriminante(a, b, c);
      verificarRaizes(a, b, x1, x2, discr);
      
    }
    public static double lerValores(double val){
        val = LER.nextDouble();
        return val;
    }
        public static void verificarRaizes(double a, double b, double x1, double x2, double discr){
        if((a == 0)||(discr < 0)){
            imprimirImpossibilidade();
        }
        
        
        else {
            x1 = calcularX1(a, b, discr);
            x2 = calcularX2(a, b, discr);
            imprimirRaizes(x1, x2);
        }
    }
    public static double calcularDiscriminante(double a, double b, double c){
        double delta = 0;
        delta = pow(b,2) - (4 * a * c);
        return delta;
    }
    public static double calcularX1(double a, double b, double discr){
        double x1 = 0;
        double raizD = 0;
        raizD = sqrt(discr);
        x1 = (- b + raizD)/ (2 * a);
        return x1;
    }
    public static double calcularX2(double a, double b, double discr){
        double x2 = 0;
        double raizD = 0;
        raizD = sqrt(discr);
        x2 = (- b - raizD)/ (2 * a);
        return x2;
    }

    public static void imprimirImpossibilidade(){
        System.out.println("Impossivel calcular");
    }
    public static void imprimirRaizes(double x1, double x2){
        System.out.format("R1 = %.5f\n", x1);
        System.out.format("R2 = %.5f\n", x2);
    }
    public static void imprimir1raiz(double x1){
        System.out.format("R1 = %.5f\n", x1);
    }
}
