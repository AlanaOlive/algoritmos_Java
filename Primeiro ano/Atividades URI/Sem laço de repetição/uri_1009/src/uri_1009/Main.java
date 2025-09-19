package uri_1009;

import java.util.Scanner;

public class Main {

    final static Scanner LER = new Scanner(System.in);

    public static void main(String[] args) {
        String nome = " ";
        double salarioFixo = 0;
        double montante = 0;
        double total = 0;

        nome = lerNome(nome);
        salarioFixo = lerValores(salarioFixo);
        montante = lerValores(montante);
        total = calcularTotal(salarioFixo, montante);

        imprimirTotal(total);

    }

    public static String lerNome(String nome) {
        nome = LER.next();
        return nome;
    }

    public static double lerValores(double val) {
        val = LER.nextDouble();
        return val;
    }

    public static double calcularTotal(double salarioF, double montante) {
        double total = 0;
        total = (salarioF + (montante * 0.15));
        return total;
    }

    public static void imprimirTotal(double total) {
        System.out.format("TOTAL = %.2f\n", total);
    }

}
