package trabalho.pkg1;

import java.util.Scanner;

public class Main {

    final static Scanner LER = new Scanner(System.in);

    public static void main(String[] args) {

        int QTDpessoas = 0;
        System.out.println("Informe a quantidade de pessoas que irão inserir dados");
        QTDpessoas = lerValor(QTDpessoas);
        //vetores abaixo
        String tipoDeEspelho[] = new String[QTDpessoas];
        float posiOb[] = new float[QTDpessoas];
        String imagem[] = new String[QTDpessoas];
        float foco[] = new float[QTDpessoas];
        float vertice[] = new float[QTDpessoas];
        float centroDeCurvatura[] = new float[QTDpessoas];
        sysOut();
        //laço de leitura com alguns xunxoskkk
        for (int i = 0; i < foco.length; i++) {
            System.out.println("Tipo de espelho : ");
            tipoDeEspelho[i] = lerEspelho();
            System.out.println("Distância do objeto em relação ao espelho;");
            posiOb[i] = lerValores(posiOb[i]);
            System.out.println("Centro de curvatura;");
            centroDeCurvatura[i] = lerValores(centroDeCurvatura[i]);
            System.out.println("Foco;");
            foco[i] = lerValores(foco[i]);
            System.out.println("Vértice.");
            vertice[i] = lerValores(vertice[i]);

        }
        //laço de classificação
        for (int i = 0; i < posiOb.length ; i++) {
            if (tipoDeEspelho[i].equals("concavo")) {
                imagem[i] = classifEspeConcavo(posiOb, centroDeCurvatura, vertice, foco, i);

            } else {
                imagem[i] = "Imagem virtual e menor que o objeto";
            }
        }

        imprimir(imagem);
    }

    public static String lerEspelho() {
        String espelho = " ";
        espelho = LER.next();
        return espelho;
    }

    public static float lerValores(float val) {       
        val = LER.nextFloat();        
        return val;
    }

    public static int lerValor(int val) {
        do {
            val = LER.nextInt();
        } while (val <= 0);
        return val;
    }

    public static String classifEspeConcavo(float posiOb[], float C[], float V[], float F[], int i) {
        String imagem = " ";
        if (posiOb[i] > C[i] && posiOb[i] > F[i] && posiOb[i] > V[i]) {
            imagem = "Imagem real e menor que o objeto";
        }
        if (posiOb[i] == C[i] && posiOb[i] > F[i] && posiOb[i] > V[i]) {
            imagem = "Imagem real e tamanho igual ao objeto";
        }
        if (posiOb[i] > F[i] && posiOb[i] < C[i] && posiOb[i] > V[i]) {
            imagem = "Imagem real e maior que o objeto";
        }
        if (posiOb[i] == F[i] && posiOb[i] > V[i] && posiOb[i] < C[i]) {
            imagem = "Imagem formada no infinito";
        }
        if (posiOb[i] > V[i] && posiOb[i] < F[i] && posiOb[i] < C[i]) {
            imagem = "Imagem virtual e maior que o objeto";
        }

        return imagem;
    }

    public static void sysOut() {
        System.out.println("Informe respectivaemente : ");                             
    }

    public static void imprimir(String imagem[]) {
        for (int i = 0; i < imagem.length; i++) {
            System.out.println("Resposta" + (i +1) + ": " + imagem[i]);
        }

    }
}
