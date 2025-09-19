
package uri_1238;

import java.util.Scanner;

public class Main {

    final static Scanner sc = new Scanner(System.in);
    
    public static void main(String[] args) {
        int n = 0;
        String in1 = " ";
        String in2 = " ";
        String fraseOut = " ";
        int maior =0;
        n = lerN();
        for(int i = 0; i < n; i++){
            in1 = lerF();
            in2 = lerF();
            char [] ch1 = in1.toCharArray();
            char [] ch2 = in2.toCharArray();
             maior = compTam(ch1, ch2);
             combinador(ch1, ch2, maior);
        }
    }
   
    
    public static int lerN(){
        int n = 0;
        n = sc.nextInt();
        return n;
    }
    public static String lerF(){
        String f = " ";
        f = sc.next();
        return f;
    }

     public static int compTam(char[] ch1, char[] ch2){
        int maior = 0;
        if(ch1.length > ch2.length){
            maior = ch1.length;
        }        
        else maior = ch2.length;
        return maior;
    }
     public static void combinador(char ch1[], char ch2 [], int maior){
         for(int i = 0; i < maior;i++){
             if(i < ch1.length){
                 System.out.print(ch1[i]);
             }
             if(i < ch2.length){
                 System.out.print(ch2[i]);
             }
             
         }System.out.println("");
     }
}
