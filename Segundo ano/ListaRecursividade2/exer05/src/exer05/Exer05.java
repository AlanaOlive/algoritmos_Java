
package exer05;

import java.util.Scanner;
public class Exer05 {

   static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        int n = 0;
        n = sc.nextInt();
        System.out.println(calcF(n));
    }
    static int calcF(int n){
        int r = 0;
        if(n == 0){
            return 0;
        }
        if(n == 1){
            return 1;
        }
        else{
            return  calcF(n - 1) + calcF(n - 2);
        }
    }
}
