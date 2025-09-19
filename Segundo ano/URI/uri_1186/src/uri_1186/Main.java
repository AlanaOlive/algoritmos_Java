package uri_1186;

import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static int m = 4;
    static int n = 4;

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

    public static double calcularS(double mat[][]) {
        double soma = 0;
        int aux = 0;
        for (int i = mat.length -1; i > aux; i--) {
            for (int j = mat.length - 1; j >= aux; j--) {
                soma += mat[i][j];
            }
            aux++;
        }
        return soma;
    }

    public static void imprimir(double resultado) {
        System.out.format("%.1f\n", resultado);
    }
}
