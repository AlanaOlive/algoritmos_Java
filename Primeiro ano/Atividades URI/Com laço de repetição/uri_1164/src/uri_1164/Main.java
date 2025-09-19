package uri_1164;


import java.util.Scanner;

/**
 *
 * @author Alana
 */
public class Main {

final static Scanner LER = new Scanner(System.in);

    public static void main(String[] args) {
        int numCasos = 0;
        numCasos = lerNumCasos(numCasos);
        verificarPerfeicao(numCasos);

    }

    public static int lerNumCasos(int var) {
        do {
            var = LER.nextInt();

        } while (var <= 0 || var > 20);
        return var;
    }

    public static int lerNumeros(int num) {
        do {
            num = LER.nextInt();
        } while (num < 1 || num > 1000000000);
        return num;
    }

    public static void verificarPerfeicao(int var) {
        int i2 = 0; 
        int num = 0;
        for (int i = 1; i <= var; i++) {
               
            num = lerNumeros(num);
            i2 = num-1;
                int soma = 0;
                 String resultado = " ";
        do{
                                               
            if(num %i2 == 0){
                soma += i2;
            }
            i2--;       
            }while(i2 >= 1);
            if(soma == num){
                resultado = " eh perfeito";
            }else{
                resultado = " nao eh perfeito";
            }
            imprimir(num,resultado);
            
        }
    }

    public static void imprimir(int num, String resultado) {
        System.out.println(num + resultado);
    }
}
