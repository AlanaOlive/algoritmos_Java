package uri_1094;

import java.util.Scanner;

/**
 *
 * @author Alana
 */
public class Main {

    final static Scanner LER = new Scanner(System.in);

    public static void main(String[] args) {
        int n = 0;
        n = lerN(n);
        verificarCobaias(n);
    }

    public static int lerN(int n) {
        n = LER.nextInt();
        return n;
    }

    public static int lerQTD() {
        int quantidade = 0;  
        do{
            quantidade = LER.nextInt();
        }while(quantidade < 0 || quantidade > 15);
        return quantidade;
    }
    public static char lerTipo(char tipo){
        tipo = LER.next().charAt(0);
        return tipo;
    }
    public static void verificarCobaias(int n){
        int QTD = 0;
        char tipo = ' ';
        int total = 0;
        int totalC = 0;
        int totalS = 0;
        int totalR = 0;
        double percentC = 0f;
        double percentS = 0f;
        double percentR = 0f;
                
        for(int i = 0; i < n; i++){
            QTD = lerQTD();
            tipo = lerTipo(tipo);
            total += QTD;
            if(tipo == 'C'){
                totalC += QTD;
            }else if(tipo == 'S'){
                totalS += QTD;
            }else if(tipo == 'R'){
                totalR += QTD;
            }
            
        }
        percentC = calcularPercent(total, totalC);
        percentR = calcularPercent(total, totalR);
        percentS = calcularPercent(total, totalS);
        
        imprimir(total, totalC, totalR, totalS);
        imprimirPercent(percentC, percentR, percentS);
    }
    public static void imprimir(int total,int totalC, int totalR, int totalS){
        System.out.println("Total: "+total+" cobaias");
        System.out.println("Total de coelhos: "+totalC);
        System.out.println("Total de ratos: "+totalR);
        System.out.println("Total de sapos: "+totalS);
    }
    public static void imprimirPercent(double percentC, double percentR, double percentS){
        System.out.format("Percentual de coelhos: %.2f",percentC);
        System.out.println(" %");
        System.out.format("Percentual de ratos: %.2f",percentR);
        System.out.println(" %");
        System.out.format("Percentual de sapos: %.2f",percentS);
        System.out.println(" %");
    }
    public static double calcularPercent(int total, int var){
        double percent = 0;
        percent =  (var* 100.0) / total;
        return percent;
    }
}
