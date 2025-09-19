
package uri_1257;

import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    
    public static void main(String[] args) {
        int n = 0;
        n = lerN();
        int l = 0;
        char[] alfab = {'A','B','C','D','E','F','G','H','I','J','K','L','M','N','O','P','Q','R','S','T','U','V','W','X','Y','Z'};                
        String str = " ";
        
        for(int i = 0;i < n;i++){
        int r = 0;
        int x = 0;
        int posi = 0;
            l = lerL();
            for(int j = 0; j < l; j++){
                str = sc.next();
                char[] ch = str.toCharArray();
                r += calcular(ch, alfab, j,r, posi, x);
                
            }
            System.out.println(r);
        }
    } 
    public static int lerN(){
        return sc.nextInt();
    }
    public static int lerL(){
       int l = 0;
        do{
           l = sc.nextInt();
       }while(l < 1 || l > 100);
        return l;
    }
    public static int calcular(char[]ch, char[] alf, int j,int resul,int posi,int x){         
        for(int i = 0; i < ch.length; i++){
            for(int k = 0; k < alf.length;k++){
                if(ch[i] == alf[k]){
                    posi = k;
                    resul+= posi;  
                    break;
                }
            }
        }
        resul+= j;
        for(int a = 0; a < ch.length;a++){
            x += a;
        }
        resul+= x;
        posi = 0;
        x = 0;
        return resul;
       
    }
}
