/*todo errado kkkk*/
package exe_05;

import java.util.Scanner;
import java.text.SimpleDateFormat;
public class Main {

    static Scanner sc = new Scanner(System.in);
    
    public static void main(String[] args) {
        String hor1 = " ";
        String hor2 = " ";
        hor1 = ler();
        hor2 = ler();  
        String[] vet1 = hor1.split(":");
        String[] vet2 = hor2.split(":");
        int[] resul = new int[3] ;
        SimpleDateFormat sdf = new SimpleDateFormat("hh:mm:ss");
        
        resul = calcular(vet1, vet2);
        imprimir(resul, sdf);
    }
    public static String ler(){
        String str = " ";
        str = sc.nextLine();
        return str;
    }
    public static int[] calcular(String [] vet1,String[] vet2){
        int[] soma = new int[3];
        int h1 = 0;
        int h2 = 0;
        int m1 = 0;
        int m2 = 0;
        int s1 = 0;
        int s2 = 0;
        int x = 0;
        int y = 0;
        int z = 0;
        h1 = Integer.parseInt(vet1[0]);
        m1 = Integer.parseInt(vet1[1]);
        s1 = Integer.parseInt(vet1[2]);
 
        h2 = Integer.parseInt(vet2[0]);          
        m2 = Integer.parseInt(vet2[1]);
        s2 = Integer.parseInt(vet2[2]);
        
        x = s1 + s1;
        if(x >= 60){
            x = 00;
            y+=1;
        }
        y = m1 + m2;
        if(y >= 60){
            y = 00;
            z+=1;
        }
        z = h1 + h2;
        
        
        soma[0] = z;
        soma[1] = y;
        soma[2] = x;
        return soma;
    }

    public static void imprimir(int[] re, SimpleDateFormat sdf){
        for(int i = 0; i < re.length; i++){
            System.out.println(sdf.format(re[i]));
        }
    }
}
