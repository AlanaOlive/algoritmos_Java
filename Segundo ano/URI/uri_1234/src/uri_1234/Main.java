
package uri_1234;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    
    public static void main(String[] args) {
        
           String str = " ";           
           str = sc.nextLine();           
           char [] ch = str.toCharArray();
           char [] resul = new char[ch.length];
           resul = formatar(ch);
            imprimir(resul);
                
    }
    public static char[] formatar(char[] ch){
        char [] resul = new char[ch.length];
        for(int i = 0; i < ch.length;i++){
            if(Character.isLetter(ch[i])){
                resul[i] = auxiliar(ch, i);    
                
            }else{
                resul[i] = ch[i];
                
            }
        }
        return resul;
    }
    public static char auxiliar(char[] ch, int i){
        char aux = ' ';
        if(i % 2 == 0){
            aux = Character.toUpperCase(ch[i]);
        }else{
            aux = Character.toLowerCase(ch[i]);
        }
        return aux;
    }
    public static void imprimir(char[] r){
        for(int i = 0; i < r.length;i++){
            System.out.print(r[i]);
        }
        System.out.println("");
    }
}
