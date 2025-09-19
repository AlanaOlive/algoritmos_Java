package uri_1045;

import static java.lang.Math.pow;
import java.util.Scanner;

/**
 *
 * @author Alana
 */
public class Main {

    final static Scanner LER = new Scanner(System.in);

    public static void main(String[] args) {
        double a1 = 0;
        double b1 = 0;
        double c1 = 0;

        double a = 0;
        double b = 0;
        double c = 0;

        a1 = lerValores(a1);
        b1 = lerValores(b1);
        c1 = lerValores(c1);

        a = ordenarA(a1, b1, c1);
        b = ordenarB(a1, b1, c1);
        c = ordenarC(a1, b1, c1);
        verificarTriangulo(a, b, c);
    }

    public static double ordenarA(double a1, double b1, double c1) {
        double maior = 0;
        if (a1 >= b1 && a1 >= c1) {
            maior = a1;
        }
        if (b1 >= a1 && b1 >= c1) {
            maior = b1;
        } else {
            maior = c1;
        }
        return maior;
    }

    public static double ordenarC(double a1, double b1, double c1) {
        double menor = 0;
        if (b1 <= c1 && b1 <= a1) {
            menor = b1;
        } else if (a1 <= b1 && a1 <= c1) {
            menor = a1;
        } else {
            menor = c1;
        }
        return menor;
    }

    public static double ordenarB(double a1, double b1, double c1) {
        double medio = 0;
        if (b1 >= c1 && b1 <= a1) {
            medio = b1;
        } else if (c1 >= b1 && c1 <= a1) {
            medio = c1;
        } else {
            medio = a1;
        }
        return medio;
    }

    public static void verificarTriangulo(double a, double b, double c) {
        double r1 = 0;
        double r2 = 0;

        r1 = operacao1(a, b, c);
        r2 = operacao2(b, c);

        if (a >= r1) {
            imprimirNT();
        }
        if (pow(a, 2) == r2) {
            imprimirTR();
        }
        if (pow(a, 2) > r2) {
            imprimirTO();
        }
        if (pow(a, 2) < r2) {
            imprimirAC();
        }
        if (a == b && a == c) {
            imprimirTE();
        }
        if ((a == b && c != a) || (a == c && b != c) || (c == b && a != b)) {
            imprimirTI();
        }
    }

    public static double lerValores(double val) {
        val = LER.nextDouble();
        return val;
    }

    public static void imprimirNT() {
        System.out.println("NAO FORMA TRIANGULO");
    }

    public static void imprimirTR() {
        System.out.println("TRIANGULO RETANGULO");
    }

    public static void imprimirTO() {
        System.out.println("TRIANGULO OBTUSANGULO");
    }

    public static void imprimirAC() {
        System.out.println("TRIANGULO ACUTANGULLO");
    }

    public static void imprimirTE() {
        System.out.println("TRIANGULO EQUILATERO");
    }

    public static void imprimirTI() {
        System.out.println("TRIANGULO ISOCELES");
    }

    public static double operacao1(double a, double b, double c) {
        double resultado = 0;
        resultado = b + c;
        return resultado;
    }

    public static double operacao2(double b, double c) {
        double resultado = 0;
        resultado = pow(b, 2) + pow(c, 2);
        return resultado;
    }

}
