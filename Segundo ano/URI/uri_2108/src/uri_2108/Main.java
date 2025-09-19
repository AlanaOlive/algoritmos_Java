
package uri_2108;

import java.util.Scanner;
public class Main {

    static Scanner sc = new Scanner(System.in);
    
    public static void main(String[] args) {
        String str = " ";
        boolean boo = true;
        while(boo == true){
            str = sc.nextLine();
            if(str.equals("0")){
                boo = false;
            }else{
                char[] ch = str.toCharArray();
                String [] vetStr = str.split(" ");
                cont(vetStr);
            }                                                            
        }
    }
    public static void cont(String[] vetStr){
        int vetInt[] = new int[vetStr.length];
        for(int i = 0; i < vetStr.length;i++){
           vetInt[i] = vetStr[i].length(); 
        }
        
    }
    
    static void imprimir(int[] vetInt){
        for(int i = 0; i < vetInt.length;i++){
            System.out.print(vetInt[i]);
        }
    }
}
