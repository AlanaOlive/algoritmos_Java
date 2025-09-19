
package uri_1244;
import java.util.Scanner;
import java.util.ArrayList;

public class Main {

    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
         int n = sc.nextInt();  
         sc.nextLine();
        for(int i = 0; i < n; i++){
            ArrayList<String> aL = new ArrayList<String>();
            String str = " ";
            str = sc.nextLine();
            String[] vetStr = str.split(" ");
            aL = ord(vetStr);
            impr(aL);
        }        
    }
    private static ArrayList ord(String [] vtStr){
       ArrayList<String> aL = new ArrayList<String>();
       String aux1 = " ";
       String aux2 = " ";            
       for(int i = 0; i < vtStr.length; i++){
           aL.add(vtStr[i]);           
       }      
       for(int i = 0; i < aL.size();i++){
            for(int j = 0; j < aL.size()-1;j++)
                if(aL.get(j).length()< aL.get(j+1).length()){
                aux1 = aL.get(j+	1);
                aL.set(j+1, aL.get(j));
                aL.set(j,aux1);
            }
        }

       return aL;
   }    
    private static void impr(ArrayList<String>al){
        for(int i = 0; i < al.size();i++){ 
            if(i < al.size()-1)
                System.out.print(al.get(i)+" ");
            else 
                System.out.println(al.get(i));
        }        
        
    }
}
