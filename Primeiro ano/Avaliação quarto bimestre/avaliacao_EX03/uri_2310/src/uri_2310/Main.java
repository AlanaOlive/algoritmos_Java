package uri_2310;

import java.util.Scanner;

public class Main {

    final static Scanner LER = new Scanner(System.in);

    public static void main(String[] args) {
        int n = 0;
        String nome = " ";
        n = lerN(n);
        int qtdRealizados[] = new int[3];
        int qtdAcertos[] = new int[3];
        for (int i = 0; i < n; i++) {
            nome = lerNome(nome);
            qtdRealizados = preencherVet(qtdRealizados);
            qtdAcertos = preencherVet(qtdAcertos);
        }
        calcularPercent(qtdRealizados, qtdAcertos);
    }

    public static int lerN(int n) {
        do {
            n = LER.nextInt();
        } while (n < 0 || n > 100);
        return n;
    }

    public static String lerNome(String nom) {
        nom = LER.next();
        return nom;
    }

    public static int lerReali(int r) {
        do {
            r = LER.nextInt();
        } while (r < 0 || r > 10000);
        return r;
    }

    public static int[] preencherVet(int vet[]) {
        for (int i = 0; i < vet.length; i++) {
            vet[i] += lerReali(vet[i]);
        }
        return vet;
    }

    public static void calcularPercent(int qtdReali[], int qtdAcer[]) {
        double percent1 = 0;
        double percent2 = 0;
        double percent3 = 0;
        percent1 = (qtdAcer[0] * 100) / qtdReali[0];
        percent2 = (qtdAcer[1] * 100) / qtdReali[1];
        percent3 = (qtdAcer[2] * 100) / qtdReali[2];
        imprimir(percent1, percent2, percent3);
    }

    public static void imprimir(double percent1, double percent2, double percent3) {
        System.out.format("Pontos de Saque: %.2f %%.\n", percent1);
        System.out.format("Pontos de Bloqueio: %.2f %%.\n", percent2);
        System.out.format("Pontos de Ataque: %.2f %%.\n", percent3);
    }
}
