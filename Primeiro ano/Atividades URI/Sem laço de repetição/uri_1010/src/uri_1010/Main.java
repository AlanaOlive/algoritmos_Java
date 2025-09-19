package uri_1010;

import java.util.Scanner;

public class Main {

    final static Scanner LER = new Scanner(System.in);

    public static void main(String[] args) {
        int codigo1 = 0;
        int codigo2 = 0;
        int QTDpecas1 = 0;
        int QTDpecas2 = 0;
        float valorPeca1 = 0f;
        float valorPeca2 = 0f;
        float valorAPagar = 0f;

        codigo1 = lerValoresInt(codigo1);
        QTDpecas1 = lerValoresInt(QTDpecas1);
        valorPeca1 = lerValorPeca(valorPeca1);

        codigo2 = lerValoresInt(codigo2);
        QTDpecas2 = lerValoresInt(QTDpecas2);
        valorPeca2 =  lerValorPeca(valorPeca2);

        valorAPagar =  calcularValorAPagar(QTDpecas1, valorPeca1, QTDpecas2, valorPeca2);

        imprimirResultado(valorAPagar);

    }

    public static int lerValoresInt(int val) {
        val = LER.nextInt();
        return val;
    }

    public static float lerValorPeca(float val) {
        val = LER.nextFloat();
        return val;
    }

    public static float calcularValorAPagar(int QTDp1, float valorPeca1, int QTDp2, float valorPeca2) {
        float resultado = 0;
        resultado = (QTDp1 * valorPeca1 + QTDp2 * valorPeca2);
        return resultado;
    }

    public static void imprimirResultado(double resultado) {
        System.out.format("VALOR A PAGAR: %.2f\n", resultado);
    }
}
