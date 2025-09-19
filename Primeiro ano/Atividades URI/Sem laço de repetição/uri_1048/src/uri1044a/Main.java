package uri1044a;

import java.util.Scanner;

/**
 *
 * @author Alana
 */
public class Main {

    final static Scanner LER = new Scanner(System.in);

    public static void main(String[] args) {
        float salarioInic = 0f;
        salarioInic = lerSalario(salarioInic);
        verificarReajuste(salarioInic);
    }

    public static float lerSalario(float salario) {
        salario = LER.nextFloat();
        return salario;
    }

    public static void verificarReajuste(float salarioInic) {
        int porcentagem = 0;
        double reajuste = 0;
        double novoSalario = 0;
        if ((salarioInic > 0.00) && (salarioInic <= 400.00)) {
            porcentagem = 15;
            reajuste = calcularReajuste(salarioInic, porcentagem);
            novoSalario = calcularNovoSalario(salarioInic, reajuste);
            imprimir(novoSalario, reajuste, porcentagem);
        }
        if ((salarioInic >= 400.01) && (salarioInic <= 800.00)) {
            porcentagem = 12;
            reajuste = calcularReajuste(salarioInic, porcentagem);
            novoSalario = calcularNovoSalario(salarioInic, reajuste);
            imprimir(novoSalario, reajuste, porcentagem);
        }
        if ((salarioInic >= 800.01) && (salarioInic <= 1200.00)) {
            porcentagem = 10;
            reajuste = calcularReajuste(salarioInic, porcentagem);
            novoSalario = calcularNovoSalario(salarioInic, reajuste);
            imprimir(novoSalario, reajuste, porcentagem);
        }
        if ((salarioInic >= 1200.01) && (salarioInic <= 2000.00)) {
            porcentagem = 7;
            reajuste = calcularReajuste(salarioInic, porcentagem);
            novoSalario = calcularNovoSalario(salarioInic, reajuste);
            imprimir(novoSalario, reajuste, porcentagem);
        } 
        if(salarioInic > 2000){
            porcentagem = 4;
            reajuste = calcularReajuste(salarioInic, porcentagem);
            novoSalario = calcularNovoSalario(salarioInic, reajuste);
            imprimir(novoSalario, reajuste, porcentagem);
        }
    }

    public static double calcularReajuste(float salario, int porcentagem) {
        double reajuste = 0;
        reajuste = (salario * (((double) porcentagem) / 100));
        return reajuste;
    }

    public static double calcularNovoSalario(double salarioInic, double reajuste) {
        double novoSalario = 0;
        novoSalario = salarioInic + reajuste;
        return novoSalario;
    }

    public static void imprimir(double novoSalario, double reajuste, int porcentagem) {
        System.out.format("Novo salario: %.2f\n", novoSalario);
        System.out.format("Reajuste ganho: %.2f\n", reajuste);
        System.out.println("Em percentual: " + porcentagem + " %");
    }
}
