
package exer04;
import java.util.Scanner;

public class Exer04 {

    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        int n = 0;
        n = sc.nextInt();
        convrt(n);
        System.out.println("");
    }
    static void convrt(int n){        
        if(n/2 != 0){
            convrt(n/2);
        }
        System.out.print(n%2);
    }
}
