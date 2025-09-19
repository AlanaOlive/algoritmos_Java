
package exe_09;

import java.util.Scanner;



public class Main {

    static Scanner sc = new Scanner(System.in);
    
    public static void main(String[] args) {
        String numr = " ";
        numr = ler();
        char vet[] = numr.toCharArray();
        String resp[] = new String[vet.length];
        resp = comparar(vet);
        imprimir(resp);
    }
    public static String ler(){
        String str = " ";
        str = sc.nextLine();
        return str;
    }
    public static String[] comparar(char vet[]){
        String resul[] = new String[vet.length];
        for(int i = 0; i < vet.length; i++){
            switch(vet[i]){
                case '0':{
                    resul[i] = "zero";
                    break;
                }
                case '1':{
                    resul[i] = "um";
                    break;
                }
                case '2':{
                    resul[i] = "dois";
                    break;
                }
                case '3':{
                    resul[i] = "três";
                    break;
                }
                case '4' :{
                    resul[i] = "quatro";
                    break;
                }         
                case '5':{
                    resul[i] = "cinco";
                    break;
                }
                case '6':{
                    resul[i] = "seis";
                    break;
                }
                case '7':{
                    resul[i] = "sete";
                    break;
                }
                case '8':{
                    resul[i] = "oito";
                    break;
                }
                case '9':{
                    resul[i] = "nove";
                }
            }
        }
        return resul;
    }
    public static void imprimir(String[] resp){
        for(int i = 0; i < resp.length;i++){
            System.out.print(resp[i] + ", ");
        }
    }
}
