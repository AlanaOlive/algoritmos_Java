package uri_1015;

import static java.lang.Math.pow;
import static java.lang.Math.sqrt;
import java.util.Scanner;

public class Main {

    final static Scanner LER = new Scanner(System.in);

    public static void main(String[] args) {
        float x1 = 0f;
        float y1 = 0f;
        float x2 = 0f;
        float y2 = 0f;
        double distancia = 0f;

        x1 = lerValores(x1);
        y1 = lerValores(y1);
        x2 = lerValores(x2);
        y2 = lerValores(y2);

        distancia = calcularDistancia(x2, x1, y2, y1);
        imprimirResultado(distancia);

    }

    public static float lerValores(float val) {
        val = LER.nextFloat();
        return val;
    }

    public static double calcularDistancia(float x2, float x1, float y2, float y1) {
        double resultado = 0f;
        resultado = sqrt((pow((x2 - x1), 2) + pow((y2 - y1), 2)));
        return resultado;
    }

    public static void imprimirResultado(double distancia) {
        System.out.format("%.4f\n", distancia);
    }

}
