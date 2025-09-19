package if_else;

import java.util.Scanner;

/**
 *
 * @author ALANA
 */
public class Main {

    final static Scanner LER = new Scanner(System.in);

    public static void main(String[] args) {
        int a = 0;
        int b = 0;
        int c = 0;
        int d = 0;
        int maior = 0;
        int menor = 0;

        a = lerValores(a);
        b = lerValores(b);
        c = lerValores(c);
        d = lerValores(d);
        maior = compararMaior(a, b, c, d);
        menor = compararMenor(a, b, c, d);

        imprimir(maior, menor);
    }

    public static int lerValores(int val) {
        val = LER.nextInt();
        return val;
    }

    public static int compararMaior(int a, int b, int c, int d) {
        int w = 0;
        
        if (a > w) {
            
                w = a;
            }
             if (b > w) {
                   
            w = b; }
                
                 if(c > w) {
                w = c; }
        
                     if(d > w) {
                    w = d; }

        
        return w;
    }
    public static int compararMenor(int a, int b, int c, int d){
        int q = 99999;
         if (a < q) {
            
             q = a;
            }
             if (b < q) {
                   
             q = b; }
                
                 if(c < q) {
                  q = c; }
        
                     if(d < q) {
                      q = d; }

        
        return q;
    }

    public static void imprimir(int maior, int menor) {
        System.out.println("Maior : " + maior);
        System.out.println("Menor : " + menor);
    }
    
}