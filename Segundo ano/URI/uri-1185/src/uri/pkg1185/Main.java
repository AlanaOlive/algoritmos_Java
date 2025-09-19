package uri.pkg1185;

import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static int m = 12;
    static int n = 12;

    public static void main(String[] args) {
        char O = ' ';
        O = lerO(O);
        double mat[][] = new double[m][n];
        mat = lerMat(mat);
        double resultado = 0;
        if (O == 'S') {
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

    public static double[][] lerMat(double mat[][]) {
        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat.length; j++) {
                mat[i][j] = sc.nextDouble();
            }
        }
        return mat;
    }
    public static double calcularS(double mat[][]){
        double soma = 0;        
        int aux = 11;                       
            for (int j = 0,i = 0; j < mat.length - 1; j++) {
                for ( ; i < aux ; i++) {
                    soma += mat[j][i];
                }
                aux--;
                i = 0;
            }      
            return soma;
    }
    public static double calcularM(double mat[][]) {
        double numr = 0;
        double s = 0;
        double media = 0;
        s = calcularS(mat);
        numr = ((m * n) - m) / 2;

        media = s / numr;
        return media;
    }
    public static void imprimir(double resultado) {
        System.out.format("%.1f\n", resultado);
    }
}
