package aula_matriz;
import java.util.Scanner;

public class Aula_matriz {

    final static Scanner sc = new Scanner(System.in);
    static int m = 4;

    public static void main(String[] args) {
        int matD[][] = new int[m][m];
        int matE[][] = new int[m][m];
        char l = ' ';
        int posiL = 0;
        int posiC = 0;
        int opcao = 0;
        menuOpcoes();
        //
        while (sc.hasNext()) {            
            matD = preencherA(matD);
            matE = preencherA(matE);

            l = lerL(l);
            posiL = ler(posiL);
            posiC = ler(posiC);
            opcao = ler(opcao);
            if (l == 'D') {
                matD = verificarD(matD, posiL, opcao, posiC);
            } else {
                matE = verificarE(matE, posiL, opcao, posiC);
            }
            imprimir(matD, matE);
        }
    }

    public static int ler(int val) {
        val = sc.nextInt();
        return val;
    }

    public static int[][] preencherA(int mat[][]) {
        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat.length; j++) {
                mat[i][j] = 0;
            }
        }
        return mat;
    }

    public static void menuOpcoes() {
        System.out.println("Informe o lado em que deseja sentar - se (D ou E) e a posição da cadeira (Linha seguida de coluna)");
        System.out.println("Informe se deseja :  Reservar -> 1; \n Comprar -> 2");
    }

    public static char lerL(char l) {
        do {
            l = sc.next().charAt(0);
        } while (l != 'D' || l != 'E');
        return l;
    }

    public static int[][] verificarD(int matD[][], int posiL, int opc, int posiC) {
        while (matD[posiL][posiC] == 1 || matD[posiL][posiC] == 2) {
            if (matD[posiL][posiC] == 0) {
                matD[posiL][posiC] = opc;
            } else {
                System.out.println("Por favor escolha outra posição pois essa se encontra ocupada");
                posiL = ler(posiL);
                posiC = ler(posiC);
            }
        }
        return matD;
    }

    public static int[][] verificarE(int matE[][], int posiL, int opc, int posiC) {
        while (matE[posiL][posiC] == 1 || matE[posiL][posiC] == 2) {
            if (matE[posiL][posiC] == 0) {
                matE[posiL][posiC] = opc;
            } else {
                System.out.println("Por favor escolha outra posição pois essa se encontra ocupada");
                posiL = ler(posiL);
                posiC = ler(posiC);
            }
        }
        return matE;
    }

    public static void imprimir(int matD[][], int matE[][]) {
        System.out.println("Direita : ");
        for (int i = 0; i < matD.length; i++) {
            for (int j = 0; j < matD.length; j++) {
                System.out.println(matD[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("Esquerda : ");
        for (int i = 0; i < matE.length; i++) {
            for (int j = 0; j < matE.length; j++) {
                System.out.println(matE[i][j] + " ");
            }
            System.out.println();
        }
    }
}
