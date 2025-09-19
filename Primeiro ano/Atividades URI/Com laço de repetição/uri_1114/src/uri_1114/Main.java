
package uri_1114;

import java.util.Scanner;

/**
 *
 * @author ALUNO
 */
public class Main {

    final static Scanner LER = new Scanner(System.in);
    
    public static void main(String[] args) {
       final int senhaCorreta = 2002;
       int senhaDigitada = 0;
       
        verificarSenha(senhaCorreta);
    }
    public static int lerSenha(int x){
        x = LER.nextInt();
        return x;
    }
    public static void verificarSenha(int senhaCorreta){
        String i = " ";
        int senhaDigitada = 0;
        do{
            senhaDigitada = lerSenha(senhaDigitada);
            if(senhaDigitada == senhaCorreta){
            i = "Acesso Permitido";
        }else{
            i = "Senha Invalida";
        }
             imprimir(i);
        }while(senhaDigitada != senhaCorreta);
        
       
    }
    public static void imprimir(String i){
        System.out.println(i);
    }
}
