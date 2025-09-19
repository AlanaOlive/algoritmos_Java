
package exer04;
import java.util.Scanner;
public class Exer04 {
/*Não entendi o porquê esse deu errado*/
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        int n = 0;
        float res = 0f;
        n = sc.nextInt();
        res = calc(n);
        System.out.format("%.2f\n",res);
    }
    static float calc(int n){
        if(n == 0){
            return 1/2;
        }
        if(n == 1){
            return n + (1/2);
        }else{
            return 1 + calc(1/(n -1));
        }
        
    }
}
