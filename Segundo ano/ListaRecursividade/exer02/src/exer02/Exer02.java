
package exer02;

import java.util.Scanner;
public class Exer02 {

    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        int n = 0;
        n = sc.nextInt();
        int resul = 0;
        resul = calcF(n);
        System.out.println(resul);
    }
    static int calcF(int n){
        int f = 0;
        if(n == 0){
            return 0;
        }
        if(n == 1){
            return 1;
        }
        return f + calcF(n - 1) + f + calcF(n - 2);        
    }
}
