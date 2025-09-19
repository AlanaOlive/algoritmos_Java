package uri_1548;

import java.util.Scanner;

public class Main {

    final static Scanner LER = new Scanner(System.in);

    public static void main(String[] args) {
        int n = 0;
        n = lerN(n);
        preencherVetor(n);
    }

    public static int lerN(int n) {
        n = LER.nextInt();
        return n;
    }

    public static int lerValores(int val) {
        do {
            val = LER.nextInt();
        } while (val > 1000 || val < 0);
        return val;
    }

    public static void preencherVetor(int n) {
        int cont = 0;
        do {
            int QTD = 0;
            int QTDalunos = 0;
            QTDalunos = lerValores(QTDalunos);
            int vetor1[] = new int[QTDalunos];
            int vetor2[] = new int[QTDalunos];
            for (int i = 0; i < vetor1.length; i++) {
                vetor1[i] = lerValores(vetor1[i]);
                vetor2[i] = vetor1[i];                
            }            
            QTD = ordenarECompararVetor(vetor2, vetor1);
            imprimir(QTD);
            cont++;
        } while (cont < n);
    }

    public static int ordenarECompararVetor(int vetor2[], int vetor1[]) {
        int QTD = 0;
        int aux = 0;
        int aux1 = 0;
        for (int i = 1; i <= vetor2.length - 1; i++) {
            int i2 = 0;
            do {
                if (vetor2[i] > vetor2[i2]) {
                    aux = vetor2[i];
                    aux1 = vetor2[i2];
                    vetor2[i] = aux1;
                    vetor2[i2] = aux;
                }
                i2++;
            } while (i2 < vetor2.length);
        }
        for (int i = 0; i < vetor2.length; i++) {
            if (vetor1[i] == vetor2[i]) {
                QTD++;
            }
        }
        return QTD;
    }

    public static void imprimir(int QTD) {
        System.out.println(QTD);
    }
}
