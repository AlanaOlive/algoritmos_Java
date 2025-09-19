
package avaliacao_ex02;

import java.util.Scanner;

/**
 *
 * @author Aluno
 */
public class Main {

    final static Scanner LER = new Scanner(System.in);
    
    public static void main(String[] args) {
        while(LER.hasNext()){
            int val [] = new int[3];
            for(int i = 0; i < val.length; i++){
                val[i] = lerValores(val[i]);
            }
            char aux = 0;
            aux = verificarVencedor(val);
            imprimirVencedor(aux);
            
        }
    }
    public static int lerValores(int val){
        do{
            val = LER.nextInt();
        }while (val < 0 || val > 1);
        return val;
    }
    public static char verificarVencedor(int val[]){
        char vencedor = ' ';
        if(val[0] != val[1] && val[0] != val[2]){
            vencedor = 'A';
        }
        if(val [1] != val[0] && val[1] != val[2]){
            vencedor = 'B';
        }
        if(val[2] != val[0] && val[2] != val[1]){
            vencedor = 'C';            
        }else{
            vencedor = '*';
        }
        return vencedor;
    }
    public static void imprimirVencedor(char vencedor){
        System.out.println(vencedor);
    }
}
