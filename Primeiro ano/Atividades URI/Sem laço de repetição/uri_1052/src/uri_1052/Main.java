
package uri_1052;

import java.util.Scanner;

/**
 *
 * @author ALANA
 */
public class Main {

    final static Scanner LER = new Scanner(System.in);
    
    public static void main(String[] args) {
        String mes= " ";
        int numeral = 0;
        
        numeral = lerNumeral(numeral);
        mes = verificarMes(numeral);
        
        imprimir(mes);
        
    }
    public static int lerNumeral(int a){
        a = LER.nextInt();
        return a;
    }
    public static String verificarMes(int numeral){
        String mes = "";
        if (numeral == 1){
            mes = "January";
        }else if (numeral == 2){
            mes = "February";
        }else if (numeral == 3){
            mes = "March";
        }else if (numeral == 4){
            mes = "April";
        }else if (numeral == 5){
            mes = "May";
        }else if (numeral == 6){
            mes = "June";
        }else if (numeral == 7){
            mes = "July";
        }else if (numeral == 8){
            mes = "August";
        }else if (numeral == 9){
            mes = "September";
        }else if (numeral == 10){
            mes = "October";
        }else if (numeral == 11){
            mes = "November";
        }else if (numeral == 12){
            mes = "December";
        }
        return mes;
        
        
    }
    public static void imprimir(String mes){
        System.out.println(mes);
    }
    
}
