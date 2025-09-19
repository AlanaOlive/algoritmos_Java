
package exer03;

import java.util.Scanner;
public class Exer03 {

    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        int n = 0;
        n = sc.nextInt();
        int res = 0;
        res = calc(n);
        System.out.println(res);
    }
    static int calc(int n){
        if(n == 0){
            return 0;
        }
        return calc(n / 10) + n%10;
    }
}
