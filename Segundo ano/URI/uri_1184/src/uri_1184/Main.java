
package uri_1184;   

import java.util.Scanner;

public class Main {

    final static Scanner sc = new Scanner(System.in);
    final static int M = 12;
    final static int N = 12;
    
    public static void main(String[] args) {
       char o = ' ';
        o = lerO(o);
        float mat[][] = new float[M][N];
        mat = lerMat(mat);
        double resultado = 0f;
        if (o == 'S') {
            resultado = calcularS(mat);
        } else {
            resultado = calcularM(mat);
        }
        imprimir(resultado);
    }
    public static char lerO(char o) {
        o = sc.next().charAt(0);
        return o;
    }
    public static float[][] lerMat(float mat[][]) {
        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat.length; j++) {
                mat[i][j] = sc.nextFloat();
            }
        }
        return mat;
    }
    
    public static double calcularS(float mat[][]) {
        int aux = 1;
        double soma = 0;
        do {
            for (int j = 0; j < mat.length; j++) {
                for (int i = aux; i < mat.length ; i++) {
                    soma += mat[i][j];
                }
                aux++;
            }
        } while (aux <= mat.length - 1);
        return soma;
    }
     public static double calcularM(float mat[][]) {
        float numr = 0;
        double s = 0f;
        double media = 0f;
        s = calcularS(mat);
        numr = ((M * N) - M)/ 2;
        
        media = s / numr;
        return media;
    }

    public static void imprimir(double resultado) {
        System.out.format("%.1f\n", resultado);
    }
}
