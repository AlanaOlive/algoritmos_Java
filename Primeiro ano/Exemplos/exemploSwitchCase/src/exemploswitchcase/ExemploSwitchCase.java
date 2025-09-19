
package exemploswitchcase;

import java.util.Scanner;
public class ExemploSwitchCase {

    final static Scanner LER = new Scanner(System.in);
    
    public static void main(String[] args) {
        int e = 0;
        e =  lerE(e);
    }
    public static int lerE(int e){
        e = LER.nextInt();
        return e;
    }
}
