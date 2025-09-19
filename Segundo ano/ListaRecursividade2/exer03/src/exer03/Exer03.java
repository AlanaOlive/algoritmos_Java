
package exer03;
import java.util.Scanner;

public class Exer03 {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        int n = 0;
        n = sc.nextInt();
        float res = 0f;
        res = calc(n);
        System.out.println(res);
    }
    static float calc(int n){
        float r = 0;
        if(n >= 0){
           return 1 + calc(n -1);
        }
        return r;
    }
}
