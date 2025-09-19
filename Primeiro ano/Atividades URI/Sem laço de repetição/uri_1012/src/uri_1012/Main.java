package uri_1012;

import static java.lang.Math.pow;
import java.util.Scanner;

public class Main {

    final static Scanner LER = new Scanner(System.in);

    public static void main(String[] args) {
        float a = 0f;
        float b = 0f;
        float c = 0f;
        float areaTriang = 0f;
        float areaCir = 0f;
        float areaTrap = 0f;
        float areaQuad = 0f;
        float areaRet = 0f;

        a = lerValores(a);
        b = lerValores(b);
        c = lerValores(c);

        areaTriang = calcularATriang(a, c);
        areaCir = calcularACirculo(c);
        areaTrap = calcularATrap(a, b, c);
        areaQuad = calcularAQuad(b);
        areaRet = calcularRet(a, b);

        imprimir(areaTriang, areaCir, areaTrap, areaQuad, areaRet);

    }

    public static float lerValores(float val) {
        val = LER.nextFloat();
        return val;
    }

    public static float calcularATriang(float a, float c) {
        float area = 0f;
        area = (a * c) / 2;
        return area;
    }

    public static float calcularACirculo(float c) {
        float area = 0f;
        area = (float) (3.14159 * (c * c));
        return area;
    }

    public static float calcularATrap(float a, float b, float c) {
        float area = 0f;
        area = ((a + b) * c) / 2;
        return area;
    }

    public static float calcularAQuad(float b) {
        float area = 0f;
        area = (float) pow(b, 2);
        return area;
    }

    public static float calcularRet(float a, float b) {
        float area = 0f;
        area = a * b;
        return area;
    }

    public static void imprimir(float areaTriang, float areaCirc, float areaTrap, float areaQuad, float areaRet) {
        System.out.format("TRIANGULO: %.3f\n", areaTriang);
        System.out.format("CIRCULO: %.3f\n", areaCirc);
        System.out.format("TRAPEZIO: %.3f\n", areaTrap);
        System.out.format("QUADRADO: %.3f\n", areaQuad);
        System.out.format("RETANGULO: %.3f\n", areaRet);
    }
}
