
package uri_2174;
import java.util.Scanner;

public class Main {


    static Scanner sc = new Scanner(System.in);
    
    public static void main(String[] args) {
        int n = 0;
        n = lerN();
        String a = "";
        String resp = "";
        String[] str = new String[n];
        for(int i = 0; i < n; i++){
            a = sc.next();
            str[i] = a.toUpperCase();           
        }
        resp = verificar(str);
        System.out.println(resp);
    }
    static int lerN(){
        int n;
        do{
            n = sc.nextInt();
            
        }while(n < 1 || n > 10000);
        return n;
    }
    static String verificar(String[]str){
        String r = "";
        int x = str.length;
        final int QTD = 151;
        for(int i = 0; i < str.length; i++){
            for(int j = 0; j < str.length; j++){
                if(str[i].equals(str[j]) && i != j && str[i] != "repetido"){
                    x--;
                  str[i] = "repetido";
                }                
            }            
        }
                   
        r = "Falta(m) " + (QTD - x) +" pomekon(s)."; 
        return r;
    }
}
