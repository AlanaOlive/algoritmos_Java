
package avaliacao_ex03;

import java.util.Scanner;

/**
 *
 * @author Aluno
 */
public class Main {

    final static Scanner LER = new Scanner(System.in);
    public static void main(String[] args) {
        int t = 0;
        t = lerT(t);
        preencherVetor(t);
    }
    public static int lerT(int t){
        do{
            t = LER.nextInt();
        }while( t < 0 || t > 1000);
        return t;
    }
    public static int lerCarneiros(int car){
        car = LER.nextInt();
        return car;
    }
    public static void preencherVetor(int t ){
       int qtd = 0;
        int car = 0;
        for(int i = 0 ; i < t; i++){
            car = lerT(car);
            int carneiros[] = new int[car];
            for(int i2 = 0;i2 < carneiros.length;i2++){
                carneiros[i] = lerCarneiros(carneiros[i]);
            }
             qtd = verificarCarneiros(carneiros);
             imprimir(qtd);
        }  
        
    }
    public static int verificarCarneiros(int carneiros[]){
        int qtd = 0;
        for(int i = 0, i2 = 0; i < carneiros.length; i++ ){
            if(carneiros[i] != carneiros[2]){
                qtd += 1;
            }else{
                i2++;
            }
        }
        return qtd;
    }
    public static void imprimir(int qtd){
        System.out.println(qtd);
    }
}
