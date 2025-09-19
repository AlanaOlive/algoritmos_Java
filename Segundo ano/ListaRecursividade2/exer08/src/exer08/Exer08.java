//não deu certo 
package exer08;

import java.util.Scanner;
public class Exer08 {

    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        int n = 0;
        int x = 0;
        int r = 0;
        n = sc.nextInt();
        x = sc.nextInt();
        //r = pot(x,n);
        System.out.println(pot(x,n));
    }
    static int pot(int x, int n){       
       if(x == 0){
           return 1;
       }
       else {
           return n * pot(n,(x - 1));
       }
    }
}
