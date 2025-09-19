
package uri_1005;

import java.util.Scanner;

/**
 *
 * @author Alana
 */
public class Main {

   final static Scanner LER = new Scanner(System.in);
   
    public static void main(String[] args) {
       double a = 0;
       double b = 0;
       double media = 0;
       
       a = lerValores(a);
       b = lerValores(b);
       media = calcularMedia(a, b);
       
        imprimirMedia(media);
    }
    public static double lerValores(double val){
        val = LER.nextDouble();
        return val;
    }
    public static double calcularMedia(double A, double B){
        double resultado = 0;
        resultado = (A * 3.5 + B * 7.5) / 11;
        return resultado;
    }
    public static void imprimirMedia(double media){
        System.out.format(" MEDIA = %.5f \n" , media);
    }
}
