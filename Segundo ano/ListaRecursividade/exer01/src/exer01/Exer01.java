
package exer01;

import java.util.Scanner;
public class Exer01 {

    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        int n = 0;
        n = sc.nextInt();
        int res = 0;
        res =  calcular(n);
        System.out.println(res);
    }
     public static int calcular(int n){
        if(n == 0){
            return 0;
        }
        return n + calcular(n -1);
    }
}
