
package exe_07;

import java.util.Scanner;


public class Main {
    static Scanner sc = new Scanner(System.in);
    
    
    public static void main(String[] args) {
        String entrada = " ";
        entrada = ler();
        entrada = entrada.toUpperCase();
        char[] charac = entrada.toCharArray();        
        char auxiliar[] = new char[charac.length];
        auxiliar = invert(charac);
        String resultado = " ";        
        resultado = verifi(charac, auxiliar);
        imprimir(resultado);
    }
    public static String ler(){
        String str = " ";
        str = sc.next();
        return str;
    }
    public static char[] invert(char[] cha){
        String r = " ";
        char aux[] = new char[cha.length] ;
        for(int i = cha.length -1, j = 0; j < cha.length;i--, j++){
            aux[j] = cha[i];
        }
        return aux;
    }
    public static String verifi(char charac[], char aux[]){
        String r = " ";
        String str = new String(charac);
        String str2 = new String(aux);
        if(str.equals(str2)){
            r = "É PALINDROMO";
        }else{
            r = "NÃO É PALINDROMO";
        }
        return r;
    }
    public static void imprimir(String r){
        System.out.println(r);
    }
}
