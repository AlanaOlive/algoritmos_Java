
package uri_1014;

import java.util.Scanner;

public class Main {

    final static Scanner LER = new Scanner(System.in);
    
    public static void main(String[] args) {
        int x = 0;
        float y = 0f;
        float consumo = 0f;
        
        x = lerDistancia(x);
        y = lerCombGasto(y);
        consumo = calcular(x, y);
        
        imprimir(consumo);
    }
    public static int lerDistancia(int distancia){
        distancia = LER.nextInt();
        return distancia;
    }
    public static float lerCombGasto(float y){
        y = LER.nextFloat();
        return y;
    }
    
    
    }
    public static void imprimir(float consumo){
        System.out.format("%.3f",consumo ); 
        System.out.println(" km/l");
    }
}
