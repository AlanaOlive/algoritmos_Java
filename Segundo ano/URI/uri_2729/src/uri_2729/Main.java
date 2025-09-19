
package uri_2729;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;
public class Main {

    static Scanner sc = new Scanner(System.in);
    
    public static void main(String[] args) {
        int n = 0;
        n = sc.nextInt();
        sc.nextLine();
        for(int i = 0; i < n; i++){
            String s =  " ";
            s = sc.nextLine();
            String vetStr [] = s.split(" ");

            ArrayList<String> aL = new ArrayList<String>();
            for(int j = 0; j < vetStr.length;j++){
                if(!aL.contains(vetStr[j])){
                    aL.add(vetStr[j]);
                }                
            }
            Collections.sort(aL);                        
            for(int l = 0; l < aL.size();l++){
                if(l != aL.size()-1){
                  System.out.print(aL.get(l) + " ");  
                }else{
                    System.out.print(aL.get(l));
                    
                }                
            }
            System.out.println(""); 
        }
    }    
   
}
