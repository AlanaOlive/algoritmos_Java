package uri_1259;

import static java.lang.Math.pow;
import java.util.Scanner;

public class Main {

    final static Scanner LER = new Scanner(System.in);

    public static void main(String[] args) {
        int n = 0;
        n = lerN(n);
        int pares[] = new int[n];
        int impares[] = new int[n];        
        verifNumeros(n, pares, impares);
    }

    public static int lerN(int val) {
        do {
            val = LER.nextInt();
        } while (val <= 0 || val > pow(10, 5));
        return val;
    }

    public static int lerNum(int num) {
        num = LER.nextInt();
        return num;
    }

    public static void verifNumeros(int n, int pares[], int impares[]) {
        int aux = 0;
        for (int i = 0; i < pares.length; i++) {
            aux = lerNum(aux);
            if (aux % 2 == 0) {
                pares[i] = aux;
            } else {
                impares[i] = aux;
            }
        }
        ordenarVetores(pares, impares);      
        imprimir(pares, impares);
        
       
    }

    public static void ordenarVetores(int pares[], int impares[]) {
        int aux1 = 0;
        int aux2 = 0;
        for (int i = 1; i <= pares.length - 1; i++) {
            int i2 = 0;
            do {
                if (pares[i] < pares[i2]) {
                    aux1 = pares[i2];
                    aux2 = pares[i];
                    pares[i2] = aux2;
                    pares[i] = aux1;
                   
                }
                 i2++;
            } while (i2 < pares.length );
        }
        //
        int aux3 = 0;
        int aux4 = 0;
        for (int i = 1; i <= impares.length - 1; i++) {
            int i2 = 0;
            do {
                if (impares[i] > impares[i2]) {
                    aux3 = impares[i2];
                    aux4 = impares[i];
                    impares[i2] = aux3;
                    impares[i] = aux4;
                   
                }
                 i2++;
            } while (i2 < impares.length );
        }
        
    }

    public static void imprimir(int pares[], int impares[]) {
        for (int i = 0; i < pares.length; i++) {
           if(pares[i] > 0){
               System.out.println(pares[i]);
           }
        }
        for (int i = 0; i < impares.length; i++) {
            if(impares[i] > 0){
                System.out.println(impares[i]);
            }
        }        
    }   
}
