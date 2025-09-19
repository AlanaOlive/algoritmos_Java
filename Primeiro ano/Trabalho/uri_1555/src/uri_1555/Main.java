package uri_1555;

import static java.lang.Math.pow;
import java.util.Scanner;

public class Main {

    final static Scanner LER = new Scanner(System.in);

    public static void main(String[] args) {
        int n = 0;
        n = lerN(n);
        verificarVencedor(n);
    }

    public static int lerN(int n) {
        n = LER.nextInt();
        return n;
    }

    public static int lerIcognitas(int a) {
        do {
            a = LER.nextInt();
        } while (a < 1 || a > 100);
        return a;
    }

    public static double calcularFR(int x, int y) {
        double resultado = 0;
        resultado = ( pow((3 * x), 2) + pow(y, 2));
        return resultado;
    }

    public static double calcularFB(int x, int y) {
        double resultado = 0;              
        resultado =  (2 * pow(x, 2)) + pow((5*y),2);
        return resultado;
    }

    public static double calcularFC(int x, int y) {
        double resultado = 0;
        resultado = (-100 * x) + pow(y, 3);
        return resultado;
    }

    public static void verificarVencedor(int n) {        
        for (int i = 0; i < n; i++) {
            String vencedor = " ";
            int x = 0;
            int y = 0;
            double funcaoR = 0;
            double funcaoB = 0;
            double funcaoC = 0;

            x = lerIcognitas(x);
            y = lerIcognitas(y);
            //
            funcaoR = calcularFR(x, y);
            funcaoC = calcularFC(x, y);
            funcaoB = calcularFB(x, y);
            if (funcaoR > funcaoC && funcaoR > funcaoB) {
                vencedor = "Rafael";
            }
            if (funcaoC > funcaoB && funcaoC > funcaoR) {
                vencedor = "Carlos";
            } else if (funcaoB > funcaoR && funcaoB > funcaoC) {
                vencedor = "Beto";
            }
            imprimir(vencedor);
        }

    }

    public static void imprimir(String vencedor) {
        System.out.println(vencedor + " ganhou");
    }
}
