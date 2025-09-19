
package exer06;

import java.util.Scanner;
public class Exer06 {

    static Scanner sc  = new Scanner(System.in);
    public static void main(String[] args) {
        int x = 0;
        int y = 0;
        x = sc.nextInt();
        y = sc.nextInt();
        int r;
        r = calc(x,y);
        System.out.println(r);
    }
    static int calc(int x, int y){
        int r = 0;
        if(x != y){
            if(x%y == 0){
                r = y;
            }
            else if(x > y){
                return calc(y,(x%y));
            }
            else if(x < y){
                return x;
           }
        }
        else{
            return x;
        }
        return r;
    }
}
