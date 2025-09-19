package uri_1272;

import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int n = 0;
        n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            String str = " ";
            sc.nextLine();
            str = sc.nextLine();
            if(str.isEmpty()){
                System.out.println(" ");
                i++;
            }else{
            str = str.trim();
            String[] vetStr = str.split(" ");
            char [] vetCh = new char[vetStr.length];
            vetCh = formarPalavra(vetStr);
            imprimir(vetCh);
            }            
        }
    }

    public static char[] formarPalavra(String[] vetStr) {
        char[] vetCh = new char[vetStr.length];
        for(int i = 0, j = 0; j < vetStr.length;i++){
            if(vetStr[i].isEmpty()){
                i++;
            }else{
                vetCh[j] = vetStr[i].charAt(0);
                j++;
            }
            
        }
        return vetCh;
    }
    public static void imprimir(char[] vetCh){
        for(int i = 0; i < vetCh.length;i++){
            System.out.print(vetCh[i]);
        }
        System.out.println("");
    }
}
