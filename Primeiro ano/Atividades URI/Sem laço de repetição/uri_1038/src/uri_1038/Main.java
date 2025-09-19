
package uri_1038;

import java.util.Scanner;

/**
 *
 * @author Alana
 */
public class Main {

    final static Scanner LER = new Scanner(System.in);
    
    public static void main(String[] args) {
        int codigo = 0;
        int quantidade = 0;
        float total = 0f;
        final float PRECO1 = 4.00f;
        final float PRECO2 = 4.50f;
        final float PRECO3 = 5.0f;
        final float PRECO4 = 2.0f;
        final float PRECO5 = 1.50f;
        
        codigo = lerValores(codigo);
        quantidade = lerValores(quantidade);
        total = calcularTotal(codigo, quantidade, PRECO1, PRECO2, PRECO3, PRECO4, PRECO5);
        
        imprimir(total);
        
    }
    public static int lerValores(int val){
        val = LER.nextInt();
        return val;
    }
    public static float calcularTotal(int codigo, int quantidade, float P1, float P2, float P3, float P4, float P5){
        float resultado = 0f;
        if(codigo == 1){
            resultado = (float)(quantidade * P1);
        }
        if (codigo == 2){
            resultado = (float)(quantidade * P2);
        }
        if (codigo == 3){
            resultado = (float)(quantidade * P3);
        }
        if (codigo == 4){
            resultado = (float)(quantidade * P4);
        }
        if (codigo == 5){
            resultado = (float)(quantidade * P5);
        }
        return resultado;
    }
    public static void imprimir(float total){
        System.out.format("Total: R$ %.2f\n",total);
    }
}
