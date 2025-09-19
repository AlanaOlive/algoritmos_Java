
package uri_1871;
import java.util.Scanner;

public class Main {

   static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        int n = 0;
        int m = 0;
        int aux = 0;
        int x = 0;
        do{
           m = ler();
           n = ler();
           if(n == 0 && m == 0){
               aux = 1;
           }else{
               x = m + n;
               String str = "" + x;
               char ch[] = str.toCharArray();
               for(int i = 0; i < ch.length; i++){
                   if(ch[i] != '0'){
                       System.out.print(ch[i]);
                   }
               }
               System.out.println("");
           }
        }while(aux != 1);
        
    }
    public static int ler(){
        int n = 0;
        do{
            n = sc.nextInt();
        }while(n > 999999999);
        return n;
    }
}
