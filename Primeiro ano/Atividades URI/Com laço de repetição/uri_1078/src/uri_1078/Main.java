
package uri_1078;

import java.util.Scanner;

/**
 *
 * @author ALUNO
 */
public class Main {

    final static Scanner LER = new Scanner(System.in);
    
    public static void main(String[] args) {
        int n = 0;
        n = lerN(n);
        imprimir(n);
    }
    public static int lerN(int n){
        do{
        n = LER.nextInt();
    }while(n < 2 || n > 1000);
        return n;
    }
    public static void imprimir(int n){
        int resultado = 0;
        
        for(int i = 1; i <= 10; i++){
            resultado = calcularTabuada(i, n);
            System.out.println(i + " x " + n + " = " + resultado);
        }
    }
    public static int calcularTabuada(int i, int n){
        int resultado = 0;
        resultado = i * n;
        return resultado;
    }
}
