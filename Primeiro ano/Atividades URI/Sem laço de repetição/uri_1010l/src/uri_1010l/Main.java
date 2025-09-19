
package uri_1010l;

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
        
        codigo1 = lerValores(codigo1);
        QTDpecas1 = lerValores(QTDpecas1);
        
        
        codigo2 = lerValores(codigo2);
        QTDpecas2 = lerValores(QTDpecas2);
        
    }
    public static int lerValores(int val){
        val = LER.nextInt();
        return val;
    }
    public static float calcularValorAPagar(String QTDp1, String valorP1, String QTDp2, String valorP2){
    float resultado = 0f;
    resultado =  QTDp2 * valorP2 + valorP1 *  QTDp1;
    return resultado;
        
    }
}
