
package uri_1551;
import java.util.Scanner;
public class Main {

   static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        int n = 0;               
        n = sc.nextInt();
        sc.nextLine();
        for(int i = 0; i < n;i++){
            String str = "";
            String strOut = "";
            str = lerS();
            str = str.toLowerCase();
            strOut = verif(str);            
            System.out.println(strOut);
        }
        sc.close();
    }
    static String verif(String s){
        int cont = 0;
            cont = contar(s);
        String st = "";
        if(cont == 26){
            st = "frase completa";
        }else if(cont >= 13 && cont <= 25){
            st = "frase quase completa";
        }else if(cont < 13){
            st = "frase mal elaborada";
        }
        return st;
    }
    static String lerS(){
        String s = " ";
        s = sc.nextLine();
        return s;
        
    }
    static int contar(String s){
        int cont = 0;
        
        if(s.contains("a")){
            cont++;
        }
         if(s.contains("b")){
             cont++;
         }       
         if(s.contains("c")){
             cont++;
         }
         if(s.contains("d")){
             cont++;
         }
         if(s.contains("e")){
             cont++;
         }
         if(s.contains("f")){
             cont++;
         }
         if(s.contains("g")){
             cont++;
         }
         if(s.contains("h")){
             cont++;
         }
         if(s.contains("i")){
             cont++;
         }
         if(s.contains("j")){
             cont++;
         }
         if(s.contains("k")){
             cont++;
         }
         if(s.contains("l")){
             cont++;
         }
         if(s.contains("m")){
             cont++;
         }
         if(s.contains("n")){
             cont++;
         }
         if(s.contains("o")){
             cont++;
         }
         if(s.contains("p")){
             cont++;
         }
         if(s.contains("q")){
             cont++;
         }
         if(s.contains("r")){
             cont++;
         }
         if(s.contains("s")){
             cont++;
         }
         if(s.contains("t")){
             cont++;
         }
         if(s.contains("u")){
             cont++;
         }
         if(s.contains("v")){
             cont++;
         }
         if(s.contains("x")){
             cont++;
         }
         if(s.contains("w")){
             cont++;
         }
         if(s.contains("y")){
             cont++;
         }
         if(s.contains("z")){
             cont++;
         }
        return cont;
    }
}
