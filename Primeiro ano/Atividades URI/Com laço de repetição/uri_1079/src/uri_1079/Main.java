
package uri_1079;

import java.util.Scanner;

/**
 *
 * @author Alana
 */
public class Main {

    final static Scanner LER = new Scanner(System.in);
    
    public static void main(String[] args) {
        int n = 0;
        n = lerN(n);
        
        imprimirMedia(n);
}
    public static int lerN(int n){
        do {
            n = LER.nextInt();
        }while(n <= 0);
        return n;
    }
    public static float lerValores(float val){
        val = LER.nextFloat();
        return val;
    }
    public static void imprimirMedia(int n){
        float media = 0;
        float nota1 = 0;
        float nota2 = 0;
        float nota3 = 0;
        
        for(int i = 0; i < n; i++){
            nota1 = lerValores(nota1);
            nota2 = lerValores(nota2);
            nota3 = lerValores(nota3);
            media = calcularMedia(nota1, nota2, nota3);
            System.out.format("%.1f\n", media);
        }
        
    }
    public static float calcularMedia(float nota1, float nota2, float nota3){
        float media = 0;
        final int p1 = 2;
        final int p2 = 3;
        final int p3 = 5;
        media = ((nota1 * p1)+(nota2 * p2) + (nota3 * p3))/(p1 + p2 + p3);
        return media;
    }
}