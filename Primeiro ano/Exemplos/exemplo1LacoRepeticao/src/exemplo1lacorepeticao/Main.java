
package exemplo1lacorepeticao;

import java.util.Scanner;

/**
 *
 * @author ALUNO
 */
public class Main {
    final static Scanner LER = new Scanner(System.in);
    
    public static void main(String[] args) {
        int num = 0;
        
        num = lerNum(num);
        laco3(num);
    }
    public static int lerNum(int n ){
        System.out.println("Informe até que valor desejas que conte kkk");
        n = LER.nextInt();
        return n;
    }
    public static int laco1(int num){
        int i = 0;
        do{
            imprimir(i);
            i++;
        }while(i <= num);
        return i;
    }
    public static int laco2(int num){
        int i = 0;
        while(i <= num){
            imprimir(i);
            i++;
        }
        return i;
    }
    public static void laco3(int num){
        
        for(int i = 0; i <= num; i++){
            imprimir(i);
            
        }
        
    }
    public static void imprimir(int i){
        System.out.println(i);
    }
    
}
